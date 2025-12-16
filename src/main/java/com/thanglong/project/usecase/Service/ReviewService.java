package com.thanglong.project.usecase.Service;

import com.thanglong.project.domain.ENUM.ErrorCode;
import com.thanglong.project.domain.ENUM.OrderStatus;
import com.thanglong.project.domain.model.OrderItemModel;
import com.thanglong.project.domain.model.OrderModel;
import com.thanglong.project.domain.model.ReviewModel;
import com.thanglong.project.domain.repository.OrderItemRepository;
import com.thanglong.project.domain.repository.OrderRepository;
import com.thanglong.project.domain.repository.ReviewRepository;
import com.thanglong.project.usecase.DTO.Request.ReviewRequest;
import com.thanglong.project.usecase.Exception.WebErrorConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    private boolean checkCommentPermission(Long orderId, String username) {
        OrderModel orderModel = orderRepository.findById(orderId)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.ORDER_NOT_FOUND));
        if (!orderModel.getUsername().equals(username)) {
            throw new WebErrorConfig(ErrorCode.ORDER_ACCESS_DENIED);
        }
        return orderModel.getStatus().equals(OrderStatus.DELIVERED);
    }


    public ReviewModel create(ReviewRequest request, String username) {
        OrderItemModel orderItem = orderItemRepository.findById(request.getOrderItemId()).orElseThrow(() -> new WebErrorConfig(ErrorCode.ITEM_NOT_FOUND));
        if(!checkCommentPermission(orderItem.getOrderId(), username)){
            throw new WebErrorConfig(ErrorCode.ORDER_IS_NOT_DELIVERED);
        }
        if (reviewRepository.existsByOrderItemId(request.getOrderItemId())) {
            throw new WebErrorConfig(ErrorCode.REVIEW_ALREADY_EXISTS);
        }
        ReviewModel model = ReviewModel.builder()
                .bookId(orderItem.getBookId())
                .orderItemId(request.getOrderItemId())
                .rating(request.getRating())
                .comment(request.getComment())
                .username(username)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        return reviewRepository.save(model);
    }
    public Page<ReviewModel> getByBookId(Integer bookId,int page,int size){
        Pageable pageable= PageRequest.of(page,size);
        return reviewRepository.findByBookId(bookId,pageable);
    }
}
