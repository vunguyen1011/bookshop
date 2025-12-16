package com.thanglong.project.domain.repository;

import com.thanglong.project.domain.model.CartModel;

import java.util.Optional;

public interface CartRepository {
    CartModel save(CartModel cartModel);
    CartModel findByUsername(String username);

}
