package com.thanglong.project.infrastructure.Impl;

import com.thanglong.project.domain.model.ReviewModel;
import com.thanglong.project.domain.repository.ReviewRepository;
import com.thanglong.project.infrastructure.Entity.Review;
import com.thanglong.project.infrastructure.Mapper.ReviewMapper;
import com.thanglong.project.infrastructure.repository.ReviewJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ReviewRepositoryImpl implements ReviewRepository {

    private final ReviewJpaRepository reviewJpaRepository;
    private final ReviewMapper reviewMapper;

    @Override
    public ReviewModel save(ReviewModel reviewModel) {
        Review entity = reviewMapper.toEntity(reviewModel);
        Review saved = reviewJpaRepository.save(entity);
        return reviewMapper.toModel(saved);
    }

    @Override
    public Optional<ReviewModel> findById(Long id) {
        return reviewJpaRepository.findById(id)
                .map(reviewMapper::toModel);
    }

    @Override
    public Page<ReviewModel> findAll(Pageable pageable) {
        return reviewJpaRepository.findAll(pageable)
                .map(reviewMapper::toModel);
    }

    @Override
    public void deleteById(Long id) {
        reviewJpaRepository.deleteById(id);
    }

    @Override
    public Page<ReviewModel> findByBookId(Integer bookId, Pageable pageable) {
        return reviewJpaRepository.findByBookId(bookId, pageable)
                .map(reviewMapper::toModel);
    }

    @Override
    public boolean existsByOrderItemId(Long orderItemId) {
        return reviewJpaRepository.existsByOrderItemId(orderItemId);    }
}
