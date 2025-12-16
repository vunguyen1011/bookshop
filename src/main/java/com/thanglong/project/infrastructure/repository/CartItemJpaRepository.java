package com.thanglong.project.infrastructure.repository;

import com.thanglong.project.infrastructure.Entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemJpaRepository extends JpaRepository<CartItem,Long> {
    List<CartItem> findByCartId(Long cartId);
    Optional<CartItem> findByIdAndCartId(Long id, Long cartId);
    Optional<CartItem> findByCartIdAndBookId(Long cartId, Integer bookId);
    boolean existsByCartIdAndBookId(Long cartId, Integer bookId);
    boolean existsByIdAndCartId(Long Id,Long cartId);
    void deleteByIdAndCartId(Long id,Long cartId);
}
