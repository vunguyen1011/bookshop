package com.thanglong.project.infrastructure.Mapper;

import com.thanglong.project.domain.model.ReviewModel;
import com.thanglong.project.infrastructure.Entity.Review;
import org.springframework.stereotype.Component;

@Component
public class ReviewMapper {
    public ReviewModel toModel(Review entity) {
        if (entity == null) return null;
        return ReviewModel.builder()
                .id(entity.getId())
                .bookId(entity.getBookId())
                .username(entity.getUsername())
                .orderItemId(entity.getOrderItemId())
                .rating(entity.getRating())
                .comment(entity.getComment())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public Review toEntity(ReviewModel model) {
        if (model == null) return null;
        Review entity = new Review();
        entity.setId(model.getId());
        entity.setBookId(model.getBookId());
        entity.setOrderItemId(model.getOrderItemId());
        entity.setUsername(model.getUsername());
        entity.setRating(model.getRating());
        entity.setComment(model.getComment());
        entity.setCreatedAt(model.getCreatedAt());
        entity.setUpdatedAt(model.getUpdatedAt());
        return entity;
    }
}
