package com.thanglong.project.infrastructure.Impl;

import com.thanglong.project.domain.model.CartItemModel;
import com.thanglong.project.domain.repository.CartItemRepository;
import com.thanglong.project.infrastructure.Entity.CartItem;
import com.thanglong.project.infrastructure.Mapper.CartItemMapper;
import com.thanglong.project.infrastructure.repository.CartItemJpaRepository;
import com.thanglong.project.usecase.Exception.WebErrorConfig;
import com.thanglong.project.domain.ENUM.ErrorCode;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class CartItemRepositoryImpl implements CartItemRepository {

    private final CartItemMapper cartItemMapper;
    private final CartItemJpaRepository cartItemJpaRepository;

    @Override
    public CartItemModel save(CartItemModel cartItemModel) {
        CartItem entity = cartItemMapper.toEntity(cartItemModel);
        CartItem savedEntity = cartItemJpaRepository.save(entity);
        return cartItemMapper.toModel(savedEntity);
    }

    @Override
    public List<CartItemModel> findAllByCartId(Long cartId) {
        List<CartItem> entities = cartItemJpaRepository.findByCartId(cartId);
        return entities.stream()
                .map(cartItemMapper::toModel)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        cartItemJpaRepository.deleteById(id);
    }

    @Override
    public CartItemModel changeQuantity(Long id, Integer quantity) {
        CartItem entity = cartItemJpaRepository.findById(id)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.ITEM_NOT_FOUND));

        entity.setQuantity(quantity);

        return cartItemMapper.toModel(cartItemJpaRepository.save(entity));
    }

    @Override
    public CartItemModel findByIdAndCartId(Long id, Long cartId) {
        CartItem entity = cartItemJpaRepository.findByIdAndCartId(id, cartId).orElseThrow(
                ()-> new WebErrorConfig(ErrorCode.ITEM_NOT_FOUND));
        return cartItemMapper.toModel(entity);


    }

    @Override
    public boolean existsByCartIdAndBookId(Long cartId, Integer bookId) {
      return   cartItemJpaRepository.existsByCartIdAndBookId(cartId, bookId);
    }

    @Override
    public CartItemModel findByCartIdAndBookId(Long cartId, Integer bookId) {
        CartItem entity = cartItemJpaRepository.findByCartIdAndBookId(cartId, bookId)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.ITEM_NOT_FOUND));
        return cartItemMapper.toModel(entity);
    }

    @Override
    public CartItemModel findById(Long id) {
        var cartItem=  cartItemJpaRepository.findById(id).orElseThrow(()->new WebErrorConfig(ErrorCode.CART_ITEM_NOT_FOUND));
        return cartItemMapper.toModel(cartItem);
    }

    @Override
    public boolean existsByIdAndCartId(Long id, Long cartId) {
        return cartItemJpaRepository.existsByIdAndCartId(id, cartId);
    }

    @Override
    public void deleteByIdAndCartId(Long id, Long cartId) {
        boolean exists = cartItemJpaRepository.existsByIdAndCartId(id, cartId);
        if (!exists) {
            throw new WebErrorConfig(ErrorCode.CART_ITEM_NOT_FOUND);
        }

        cartItemJpaRepository.deleteByIdAndCartId(id, cartId);
    }
}