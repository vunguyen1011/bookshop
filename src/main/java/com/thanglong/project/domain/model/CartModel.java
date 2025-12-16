package com.thanglong.project.domain.model;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class CartModel {
    private Long id;
    private String username;
}
