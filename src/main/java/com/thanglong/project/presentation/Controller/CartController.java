package com.thanglong.project.presentation.Controller;

import com.thanglong.project.usecase.DTO.Request.CartItemRequest;
import com.thanglong.project.usecase.DTO.Response.ApiResponse;
import com.thanglong.project.usecase.DTO.Response.CartItemResponse;
import com.thanglong.project.usecase.Service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/carts")
public class CartController {

    private final CartService cartService;

    @GetMapping
    public ApiResponse<List<CartItemResponse>> getAllItem() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName(); // Lấy từ token
        var items = cartService.getAllItem(username);
        return ApiResponse.<List<CartItemResponse>>builder()
                .data(items)
                .message("Get all cart items successfully")
                .build();
    }

    @PostMapping
    public ApiResponse<CartItemResponse> addItemToCart(@RequestBody CartItemRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName(); // Lấy từ token
        var item = cartService.addItemToCart(request,username);
        return ApiResponse.<CartItemResponse>builder()
                .data(item)
                .message("Add item to cart successfully")
                .build();
    }

    @PostMapping("/change/{cartItemId}")
    public ApiResponse<Void> changeQuantity(
            @PathVariable("cartItemId") Long cartItemId,
            @RequestParam("newQuantity") Integer newQuantity) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName(); // Lấy từ token
        cartService.changeQuantity(cartItemId, newQuantity,username);
        return ApiResponse.<Void>builder()
                .message("Change success")
                .build();
    }

    @DeleteMapping("/item/{itemId}")
    public ApiResponse<Void> delete(@PathVariable Long itemId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName(); // Lấy từ token
        cartService.deleteCartItem(username,itemId);
        return ApiResponse.<Void>builder()
                .message("Delete success")
                .build();
    }
}