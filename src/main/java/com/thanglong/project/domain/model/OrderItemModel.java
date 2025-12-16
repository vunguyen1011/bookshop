package com.thanglong.project.domain.model;

import com.thanglong.project.usecase.DTO.Response.BookResponse;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemModel {
    private Long id;
    private Long orderId;
    private int quantity;
    private BigDecimal price;
    private Integer  bookId;
}
