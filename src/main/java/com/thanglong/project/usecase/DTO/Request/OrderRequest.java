package com.thanglong.project.usecase.DTO.Request;

import com.thanglong.project.infrastructure.Entity.CartItem;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OrderRequest {

    private List<Long> itemsId;
    private String namePaymentMethod;

}
