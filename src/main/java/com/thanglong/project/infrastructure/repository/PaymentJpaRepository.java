package com.thanglong.project.infrastructure.repository;

import com.thanglong.project.infrastructure.Entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentJpaRepository extends JpaRepository<Payment,Integer> {
    Optional<Payment> findByName(String name);
}
