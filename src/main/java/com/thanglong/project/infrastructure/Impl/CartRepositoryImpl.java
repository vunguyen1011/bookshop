package com.thanglong.project.infrastructure.Impl;

import com.thanglong.project.domain.model.CartModel;
import com.thanglong.project.domain.repository.CartRepository;
import com.thanglong.project.infrastructure.Entity.Cart;
import com.thanglong.project.infrastructure.Mapper.CartMapper;
import com.thanglong.project.infrastructure.repository.CartJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CartRepositoryImpl implements CartRepository {

    private final CartJpaRepository cartJpaRepository;
    private final CartMapper cartMapper; // ⭐️ Inject Mapper

    @Override
    @Transactional
    public CartModel save(CartModel cartModel) {
        Cart cartEntity = cartMapper.toEntity(cartModel);
        Cart savedEntity = cartJpaRepository.save(cartEntity);
        return  cartMapper.toModel(savedEntity);
    }

    @Override
    @Transactional
    public CartModel findByUsername(String username) {
        Optional<Cart> entityOptional = cartJpaRepository.findByUsername(username);
        Cart cartEntity = entityOptional.orElseGet(() -> {
            Cart newCart = new Cart();
            newCart.setUsername(username);
            return cartJpaRepository.save(newCart);
        });
        return cartMapper.toModel(cartEntity);
    }
}