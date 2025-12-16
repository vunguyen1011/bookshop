package com.thanglong.project.usecase.DTO.Request;

import lombok.Data;

@Data
public class CartItemRequest {
    private  Integer bookId;
    private Integer quantity;
}
