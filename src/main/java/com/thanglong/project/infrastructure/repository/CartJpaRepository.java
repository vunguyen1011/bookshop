package com.thanglong.project.infrastructure.repository;

import com.thanglong.project.infrastructure.Entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartJpaRepository extends JpaRepository<Cart,Long> {
    Optional<Cart> findByUsername(String username);
}
