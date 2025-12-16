package com.thanglong.project.infrastructure.Mapper;

import com.thanglong.project.domain.model.PaymentModel;
import com.thanglong.project.infrastructure.Entity.Payment;
import org.springframework.stereotype.Component;


@Component
public class PaymentMapper {

    public PaymentModel toModel(Payment entity) {
        if (entity == null) return null;
        return PaymentModel.builder()
                .id(entity.getId())
                .name(entity.getName())
                .build();
    }
    public Payment toEntity(PaymentModel model) {
        if (model == null) return null;
        return new Payment(
                model.getId(),
                model.getName()
        );
    }
}
