package com.thanglong.project.presentation.Controller;

import com.thanglong.project.domain.model.OrderModel;
import com.thanglong.project.usecase.DTO.Request.OrderRequest;
import com.thanglong.project.usecase.DTO.Response.ApiResponse;
import com.thanglong.project.usecase.DTO.Response.OrderResponse;
import com.thanglong.project.usecase.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ApiResponse<OrderModel> create(@RequestBody OrderRequest orderRequest) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return ApiResponse.<OrderModel>builder()
                .message("Thanh toán thành công")
                .data(orderService.createOrder(orderRequest, username))
                .build();
    }

    @GetMapping("/id/{id}")
    public ApiResponse<OrderResponse> findById(@PathVariable Long id) {
        return ApiResponse.<OrderResponse>builder()
                .message("Get success")
                .data(orderService.findById(id))
                .build();
    }

    @PatchMapping("/{id}/next-status")
    public ApiResponse<OrderResponse> changeStatus(@PathVariable("id") Long orderId) {
        OrderResponse updatedOrder = orderService.changeStatus(orderId);
        return ApiResponse.<OrderResponse>builder()
                .message("Chuyển trạng thái thành công")
                .data(updatedOrder)
                .build();
    }

    @PatchMapping("/{id}/cancel")
    public ApiResponse<OrderResponse> cancelOrder(@PathVariable("id") Long orderId) {
        OrderResponse canceledOrder = orderService.cancelOrder(orderId);
        return ApiResponse.<OrderResponse>builder()
                .message("Hủy đơn hàng thành công")
                .data(canceledOrder)
                .build();
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Page<OrderResponse>> getAllOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ApiResponse.<Page<OrderResponse>>builder()
                .message("Lấy danh sách toàn bộ đơn hàng thành công")
                .data(orderService.getAllOrders(page, size))
                .build();
    }

    @GetMapping("/my-orders")
    public ApiResponse<Page<OrderResponse>> getMyOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return ApiResponse.<Page<OrderResponse>>builder()
                .message("Lấy danh sách đơn hàng của bạn thành công")
                .data(orderService.getOrdersByUsername(username, page, size))
                .build();
    }

    @GetMapping("/my-orders/filter")
    public ApiResponse<Page<OrderResponse>> getMyOrdersByStatus(
            @RequestParam String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return ApiResponse.<Page<OrderResponse>>builder()
                .message("Lấy danh sách đơn hàng theo trạng thái thành công")
                .data(orderService.getOrdersByUsernameAndStatus(username, status, page, size))
                .build();
    }

    @GetMapping("/filter")
    public ApiResponse<Page<OrderResponse>> getOrdersByStatus(
            @RequestParam String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ApiResponse.<Page<OrderResponse>>builder()
                .message("Lọc đơn hàng theo trạng thái thành công")
                .data(orderService.getOrdersByStatus(status, page, size))
                .build();
    }
}
