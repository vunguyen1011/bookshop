package com.thanglong.project.domain.model;

import com.thanglong.project.domain.ENUM.OrderStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class OrderModel {
    private Long id;
    private String username;
    private BigDecimal totalPrice;

    private LocalDateTime createDate;
    private OrderStatus status;
    private Integer paymentMethodId;
    private String voucherCode;// tạm thời chưa làm
    private BigDecimal discountAmount; // tạm thời chưa làm
    private AddressModel addressModel;
}
