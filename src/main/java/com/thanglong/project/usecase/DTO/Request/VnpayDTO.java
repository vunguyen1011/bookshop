package com.thanglong.project.usecase.DTO.Request;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class VnpayDTO {
    private BigDecimal price;
    private String orderInfo;
    private String bankCode; // Tùy chọn
    private String language; // Tùy chọn
    private String ipAddress; // Bắt buộc bởi VNPAY
}
