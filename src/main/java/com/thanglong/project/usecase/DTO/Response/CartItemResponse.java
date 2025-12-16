package com.thanglong.project.usecase.DTO.Response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CartItemResponse {
    private Long id;
    private  BookResponse bookResponse;
    private Integer quantity;
    private Long cartId;
}
