package com.thanglong.project.infrastructure.Mapper;

import com.thanglong.project.domain.model.CartModel;
import com.thanglong.project.infrastructure.Entity.Cart;
import org.springframework.stereotype.Component;

@Component
public class CartMapper {
    public CartModel toModel(Cart cart) {
        return CartModel.builder()
                .username(cart.getUsername())
                .id(cart.getId())
                .build();
    }
    public  Cart toEntity(CartModel cartModel) {
        Cart cart = new Cart();
        cart.setId(cartModel.getId());
        cart.setUsername(cartModel.getUsername());
        return cart;
    }
}
