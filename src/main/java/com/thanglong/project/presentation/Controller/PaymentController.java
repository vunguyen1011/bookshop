package com.thanglong.project.presentation.Controller;

import com.thanglong.project.usecase.DTO.Response.ApiResponse;
import com.thanglong.project.usecase.Service.PaymentService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {
    private final PaymentService paymentService;
    @PostMapping("/vnpay/{orderId}")
    public ApiResponse<String> createVnPayPayment(
            @PathVariable Long orderId,
            HttpServletRequest request
    ) throws Exception {
        String ipAddress = extractClientIp(request);
        String paymentUrl = paymentService.createVnPayPayment(orderId, ipAddress);
        return ApiResponse.<String>builder()
                .message("Tạo link thanh toán thành công")
                .data(paymentUrl)
                .build();
    }
    @GetMapping("/vnpay-return")
    public ApiResponse<String> handleVnPayReturn(@RequestParam Map<String, String> allParams) {
        boolean isValid = paymentService.handleVnPayReturn(allParams);
        log.info("VNPAY return params: {}", allParams.get("vnp_ResponseCode"));

        if (isValid) {
            return ApiResponse.<String>builder()
                    .message("Thanh toán thành công!")
                    .data("Giao dịch hợp lệ, mã đơn: " + allParams.get("vnp_TxnRef"))
                    .build();
        } else {
            return ApiResponse.<String>builder()
                    .message("Chữ ký không hợp lệ hoặc giao dịch thất bại!")
                    .build();
        }
    }

    private String extractClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0];
        }
        return ip;
    }
}
