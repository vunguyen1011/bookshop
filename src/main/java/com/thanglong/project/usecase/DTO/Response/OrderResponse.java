package com.thanglong.project.usecase.DTO.Response;

import com.thanglong.project.domain.ENUM.OrderStatus;
import com.thanglong.project.domain.model.AddressModel;
import com.thanglong.project.domain.model.OrderItemModel;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class OrderResponse {
    private Long id;
    private String username;
    private BigDecimal totalPrice;
    private LocalDateTime createDate;
    private OrderStatus status;
    private Integer paymentMethodId;
    private AddressModel addressModel;
    private List<OrderItemResponse> items;
}
