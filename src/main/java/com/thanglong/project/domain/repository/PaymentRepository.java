package com.thanglong.project.domain.repository;

import com.thanglong.project.domain.model.PaymentModel;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository {
    PaymentModel save(PaymentModel paymentMethod);
    Optional<PaymentModel> findById(Integer id);
    List<PaymentModel> findAll();
    void deleteById(Integer id);
    Optional<PaymentModel> findByName(String name);
}
