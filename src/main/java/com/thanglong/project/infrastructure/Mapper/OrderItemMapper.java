package com.thanglong.project.infrastructure.Mapper;

import com.thanglong.project.domain.ENUM.ErrorCode;
import com.thanglong.project.domain.model.BookModel;
import com.thanglong.project.domain.model.CartItemModel;
import com.thanglong.project.domain.model.OrderItemModel;
import com.thanglong.project.domain.repository.BookRepository;
import com.thanglong.project.infrastructure.Entity.OrderItem;
import com.thanglong.project.usecase.DTO.Response.CartItemResponse;
import com.thanglong.project.usecase.DTO.Response.OrderItemResponse;
import com.thanglong.project.usecase.Exception.WebErrorConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderItemMapper {

    private final BookRepository bookRepository;
    private final BookMapper  bookMapper;

    public OrderItemModel toModel(OrderItem entity) {
        if (entity == null) return null;
        return new OrderItemModel(
                entity.getId(),
                entity.getOrderId(),
                entity.getQuantity(),
                entity.getPrice(),
                entity.getBookId()
        );
    }

    public OrderItem toEntity(OrderItemModel model) {
        if (model == null) return null;
        return new OrderItem(
                model.getId(),
                model.getOrderId(),
                model.getQuantity(),
                model.getPrice(),
                model.getBookId()
        );
    }

    public OrderItemModel tOrderItem(CartItemResponse cartItemModel, Long orderId) {
        if (cartItemModel == null) return null;
        return OrderItemModel.builder()
                .orderId(orderId)
                .price(cartItemModel.getBookResponse().getPrice())
                .quantity(cartItemModel.getQuantity())
                .bookId(cartItemModel.getBookResponse().getId())
                .build();
    }
    public OrderItemResponse toResponse(OrderItemModel orderItemModel){
        if (orderItemModel == null) return null;
        BookModel bookModel = bookRepository.findById(orderItemModel.getBookId())
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.BOOK_NOT_FOUND));
        var bookResponse = bookMapper.toResponse(bookModel);
        return OrderItemResponse.builder()
                .id(orderItemModel.getId())
                .orderId(orderItemModel.getOrderId())
                .quantity(orderItemModel.getQuantity())
                .price(orderItemModel.getPrice())
                .bookResponse(bookResponse)
                .build();
    }
}
