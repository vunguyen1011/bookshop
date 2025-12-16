package com.thanglong.project.usecase.Service;

import com.thanglong.project.domain.ENUM.ErrorCode;
import com.thanglong.project.domain.ENUM.OrderStatus;
import com.thanglong.project.domain.gateway.VnPayGateway;
import com.thanglong.project.domain.model.OrderModel;
import com.thanglong.project.domain.model.VnPayModel;
import com.thanglong.project.domain.repository.OrderRepository;
import com.thanglong.project.usecase.Exception.WebErrorConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final VnPayGateway vnPayGateway;
    private final OrderRepository orderRepository;

    private static final String VNPAY_ORDER_INFO_PREFIX = "Thanh toan don hang ";

    public String createVnPayPayment(Long orderId, String ipAddress) throws Exception {

        OrderModel order = orderRepository.findById(orderId)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.ORDER_NOT_FOUND));

        if (order.getStatus() != OrderStatus.AWAITING_PAYMENT) {
            throw new WebErrorConfig(ErrorCode.INVALID_REQUEST);
        }

        String orderInfo = VNPAY_ORDER_INFO_PREFIX + order.getId();
        VnPayModel vnPayModel = VnPayModel.builder()
                .price(order.getTotalPrice())
                .vnTxnRef(orderId.toString())
                .orderInfo(VNPAY_ORDER_INFO_PREFIX+" "+orderId)
                .language("vn")
                .ipAddress(ipAddress)
                .build();

        return vnPayGateway.createUrl(vnPayModel);
    }

    public boolean handleVnPayReturn(Map<String, String> params) {
        boolean isValidSignature = vnPayGateway.verifySignature(params);
        if (!isValidSignature) {
            throw new WebErrorConfig(ErrorCode.INVALID_SIGNATURE);
        }
        String txnRef = params.get("vnp_TxnRef");
        String responseCode = params.get("vnp_ResponseCode");
        if (txnRef == null || txnRef.isBlank()) {
            throw new WebErrorConfig(ErrorCode.INVALID_REQUEST);
        }
        OrderModel order = orderRepository.findById(Long.parseLong(txnRef))
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.ORDER_NOT_FOUND));
        boolean success = "00".equals(responseCode);
        if (success && order.getStatus() == OrderStatus.AWAITING_PAYMENT) {
            order.setStatus(OrderStatus.PROCESSING);
            orderRepository.save(order);
        } else if (!success && order.getStatus() == OrderStatus.AWAITING_PAYMENT) {
            order.setStatus(OrderStatus.CANCELLED);
            orderRepository.save(order);
        }
        System.out.println(responseCode);
        return success;
    }




}