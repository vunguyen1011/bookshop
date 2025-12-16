package com.thanglong.project.infrastructure.Mapper;

import com.thanglong.project.domain.ENUM.ErrorCode;
import com.thanglong.project.domain.model.OrderItemModel;
import com.thanglong.project.domain.model.OrderModel;
import com.thanglong.project.domain.repository.AddressRepository;
import com.thanglong.project.domain.repository.OrderItemRepository;
import com.thanglong.project.infrastructure.Entity.Order;
import com.thanglong.project.usecase.DTO.Response.OrderItemResponse;
import com.thanglong.project.usecase.DTO.Response.OrderResponse;
import com.thanglong.project.usecase.Exception.WebErrorConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OrderMapper {
    private final OrderItemRepository orderItemRepository;
    private final AddressRepository addressRepository;
    private final OrderItemMapper orderItemMapper;

    public OrderModel toModel(Order entity) {
        if (entity == null) return null;
        var address = addressRepository.findById(entity.getAddressId()).orElseThrow(() -> new WebErrorConfig(ErrorCode.ADDRESS_NOT_FOUND));
        return OrderModel.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .addressModel(address)
                .totalPrice(entity.getTotalPrice())
                .createDate(entity.getCreateDate())
                .status(entity.getStatus())
                .paymentMethodId(entity.getPaymentMethodId())
                .voucherCode(entity.getVoucherCode())
                .discountAmount(entity.getDiscountAmount())
                .build();
    }
    public Order toEntity(OrderModel model) {
        if (model == null) return null;
        return new Order(
                model.getId(),
                model.getUsername(),
                model.getTotalPrice(),
                model.getCreateDate(),
                model.getStatus(),
                model.getPaymentMethodId(),
                model.getVoucherCode(),
                model.getDiscountAmount(),
                model.getAddressModel().getId()
        );
    }
    public OrderResponse toResponse(OrderModel orderModel) {
        if (orderModel == null) return null;

        // Lấy danh sách OrderItem từ repository
        List<OrderItemResponse> items = orderItemRepository.findByOrderId(orderModel.getId()).stream()
                // Dùng OrderItemMapper để map từng OrderItemModel sang OrderItemResponse
                .map(orderItemMapper::toResponse)      // OrderItemModel -> OrderItemResponse (gọi repository tạm thời)
                .toList();

        return OrderResponse.builder()
                .id(orderModel.getId())
                .username(orderModel.getUsername())
                .addressModel(orderModel.getAddressModel())
                .items(items)
                .totalPrice(orderModel.getTotalPrice())
                .status(orderModel.getStatus())
                .createDate(orderModel.getCreateDate())
                .paymentMethodId(orderModel.getPaymentMethodId())
                .build();
    }
}
