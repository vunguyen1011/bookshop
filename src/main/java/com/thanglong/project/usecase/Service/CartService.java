package com.thanglong.project.usecase.Service;

import com.thanglong.project.domain.ENUM.ErrorCode;
import com.thanglong.project.domain.model.BookModel;
import com.thanglong.project.domain.model.CartItemModel;
import com.thanglong.project.domain.model.CartModel;
import com.thanglong.project.domain.repository.BookRepository;
import com.thanglong.project.domain.repository.CartItemRepository;
import com.thanglong.project.domain.repository.CartRepository;
import com.thanglong.project.infrastructure.Mapper.CartItemMapper;
import com.thanglong.project.usecase.DTO.Request.CartItemRequest;
import com.thanglong.project.usecase.DTO.Response.CartItemResponse;
import com.thanglong.project.usecase.Exception.WebErrorConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final BookRepository bookRepository;
    private final CartItemMapper cartItemMapper;

    public CartModel getCartByUsername(String username) {
        return cartRepository.findByUsername(username);
    }

    public List<CartItemResponse> getAllItem(String username) {
        var cart = getCartByUsername(username);
        List<CartItemModel> cartItemModels = cartItemRepository.findAllByCartId(cart.getId());
        return cartItemModels.stream()
                .map(cartItemMapper::toResponse)
                .toList();
    }

    public CartItemResponse addItemToCart(CartItemRequest request,String username) {
        var cart = getCartByUsername(username);
        BookModel book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.BOOK_NOT_FOUND));
        if (book.getStock() < request.getQuantity()) {
            throw new WebErrorConfig(ErrorCode.NOT_ENOUGH_STOCK);
        }
        if (cartItemRepository.existsByCartIdAndBookId(cart.getId(), request.getBookId())) {
            CartItemModel existingItem = cartItemRepository.findByCartIdAndBookId(cart.getId(), request.getBookId());
            int newQuantity = existingItem.getQuantity() + request.getQuantity();
            if (newQuantity > book.getStock()) {
                throw new WebErrorConfig(ErrorCode.NOT_ENOUGH_STOCK);
            }
            existingItem.setQuantity(newQuantity);
            cartItemRepository.save(existingItem);
            return cartItemMapper.toResponse(existingItem);
        }
        var cartItemModel = CartItemModel.builder()
                .cartId(cart.getId())
                .book(book)
                .quantity(request.getQuantity())
                .build();
        CartItemModel savedItem = cartItemRepository.save(cartItemModel);
        return cartItemMapper.toResponse(savedItem);
    }

    public void changeQuantity(Long cartItemId, Integer newQuantity,String username) {
        var cart=getCartByUsername(username);
        var cartItem = cartItemRepository.findByIdAndCartId(cartItemId,cart.getId());
        var book = bookRepository.findById(cartItem.getBook().getId())
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.BOOK_NOT_FOUND));
        if (newQuantity > book.getStock()) {
            throw new WebErrorConfig(ErrorCode.NOT_ENOUGH_STOCK);
        }
        cartItem.setQuantity(newQuantity);
        cartItemRepository.save(cartItem);
    }

    @Transactional
    public void deleteCartItem(String username, Long cartItemId) {
        var cart = getCartByUsername(username);
        if (!cartItemRepository.existsByIdAndCartId(cartItemId, cart.getId())) {
            throw new WebErrorConfig(ErrorCode.CART_ITEM_NOT_FOUND);
        }

        // 3. Đã xác thực, giờ xóa là an toàn
        cartItemRepository.deleteById(cartItemId); // Sửa: Dùng deleteById()
    }
    public void deleteListCartItem(String username,List<Long>ids){
         var cart=getCartByUsername(username);
        for(Long id:ids){
            cartItemRepository.deleteByIdAndCartId(id,cart.getId());
        }
    }
}