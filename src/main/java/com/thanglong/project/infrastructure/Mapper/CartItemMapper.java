package com.thanglong.project.infrastructure.Mapper;

import com.thanglong.project.domain.ENUM.ErrorCode;
import com.thanglong.project.domain.model.CartItemModel;
import com.thanglong.project.domain.repository.BookRepository;
import com.thanglong.project.infrastructure.Entity.CartItem;
import com.thanglong.project.infrastructure.Entity.OrderItem;
import com.thanglong.project.usecase.DTO.Response.CartItemResponse;
import com.thanglong.project.usecase.Exception.WebErrorConfig;
import com.thanglong.project.usecase.Service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CartItemMapper {
    private final BookRepository bookRepository;
    private  final BookMapper bookMapper;
    public CartItem toEntity(CartItemModel cartItem) {
        CartItem entity = new CartItem();
        entity.setId(cartItem.getId());
        entity.setQuantity(cartItem.getQuantity());
        entity.setBookId(cartItem.getBook().getId());
        entity.setCartId(cartItem.getCartId());
        return entity;
    }
    public CartItemModel toModel(CartItem cartItem) {
        var book=bookRepository.findById(cartItem.getBookId())
                .orElseThrow(()->new WebErrorConfig(ErrorCode.BOOK_NOT_FOUND));
        return CartItemModel.builder()
                .id(cartItem.getId())
                .quantity(cartItem.getQuantity())
                .book(book)
                .cartId(cartItem.getCartId())
                .build();
    }
    public CartItemResponse toResponse(CartItemModel cartItemModel) {
        return CartItemResponse.builder()
                .id(cartItemModel.getId())
                .quantity(cartItemModel.getQuantity())
                .bookResponse(bookMapper.toResponse(cartItemModel.getBook()))
                .cartId(cartItemModel.getCartId())
                .build();
    }
    public OrderItem tOrderItem(CartItemModel cartItemModel){
        OrderItem orderItem=new OrderItem();
        orderItem.setBookId(cartItemModel.getBook().getId());
        orderItem.setQuantity(cartItemModel.getQuantity());
        return orderItem;
    }
}
