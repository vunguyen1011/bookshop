package com.thanglong.project.usecase.DTO.Response;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
public class OrderItemResponse {
    private Long id;
    private Long orderId;
    private int quantity;
    private BigDecimal price;
    private BookResponse  bookResponse;
}
