package com.thanglong.project.domain.repository;

import com.thanglong.project.domain.model.CartItemModel;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository {
    CartItemModel save(CartItemModel cartItemModel);
    List<CartItemModel> findAllByCartId(Long cartId);
    CartItemModel findById(Long id);
    void deleteById(Long id);
     CartItemModel changeQuantity(Long id, Integer quantity);
     CartItemModel findByIdAndCartId(Long id, Long cartId);
     CartItemModel findByCartIdAndBookId(Long id, Integer bookId);
     boolean existsByCartIdAndBookId(Long cartId, Integer bookId);
     boolean existsByIdAndCartId(Long id,Long cartId);
    void deleteByIdAndCartId(Long id, Long cartId);
}
