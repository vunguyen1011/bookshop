package com.thanglong.project.domain.model;

import com.thanglong.project.usecase.DTO.Response.BookResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartItemModel {
    private Long id;
    private Long cartId;
    private BookModel book;
    private Integer quantity;
    public BigDecimal calculateTotalPrice() {
        if (book == null || book.getPrice() == null || quantity == null) {
            return BigDecimal.ZERO;
        }
        BigDecimal quantityBD = BigDecimal.valueOf(quantity);
        return book.getPrice().multiply(quantityBD).setScale(2, BigDecimal.ROUND_HALF_UP);
    }

}