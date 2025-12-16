package com.thanglong.project.infrastructure.Impl;

import com.thanglong.project.domain.model.PaymentModel;
import com.thanglong.project.domain.repository.PaymentRepository;
import com.thanglong.project.infrastructure.Entity.Payment;
import com.thanglong.project.infrastructure.Mapper.PaymentMapper;
import com.thanglong.project.infrastructure.repository.PaymentJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class PaymentRepositoryImpl implements PaymentRepository {

    private final PaymentJpaRepository paymentJpaRepository;
    private final PaymentMapper paymentMapper;

    @Override
    public PaymentModel save(PaymentModel paymentModel) {
        Payment entity = paymentMapper.toEntity(paymentModel);
        Payment saved = paymentJpaRepository.save(entity);
        return paymentMapper.toModel(saved);
    }

    @Override
    public Optional<PaymentModel> findById(Integer id) {
        return paymentJpaRepository.findById(id)
                .map(paymentMapper::toModel);
    }

    @Override
    public List<PaymentModel> findAll() {
        return paymentJpaRepository.findAll()
                .stream()
                .map(paymentMapper::toModel)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Integer id) {
        paymentJpaRepository.deleteById(id);
    }

    @Override
    public Optional<PaymentModel> findByName(String name) {
        return paymentJpaRepository.findByName(name)
                .map(paymentMapper::toModel);
    }
}
