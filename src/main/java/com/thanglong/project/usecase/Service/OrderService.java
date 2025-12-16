package com.thanglong.project.usecase.Service;

import com.thanglong.project.domain.ENUM.ErrorCode;
import com.thanglong.project.domain.ENUM.OrderStatus;
import com.thanglong.project.domain.model.AddressModel;
import com.thanglong.project.domain.model.BookModel;
import com.thanglong.project.domain.model.OrderItemModel;
import com.thanglong.project.domain.model.OrderModel;
import com.thanglong.project.domain.repository.BookRepository;
import com.thanglong.project.domain.repository.OrderItemRepository;
import com.thanglong.project.domain.repository.OrderRepository;
import com.thanglong.project.infrastructure.Mapper.BookMapper;
import com.thanglong.project.infrastructure.Mapper.OrderItemMapper;
import com.thanglong.project.infrastructure.Mapper.OrderMapper;
import com.thanglong.project.usecase.DTO.Request.OrderRequest;
import com.thanglong.project.usecase.DTO.Response.CartItemResponse;
import com.thanglong.project.usecase.DTO.Response.OrderItemResponse;
import com.thanglong.project.usecase.DTO.Response.OrderResponse;
import com.thanglong.project.usecase.Exception.WebErrorConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartService cartService;
    private final OrderItemMapper orderItemMapper;
    private final AddressService addressService;
    private final OrderMapper orderMapper;
    private final PaymentService paymentService;
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    @Transactional
    public OrderModel createOrder(OrderRequest orderRequest, String username) {
        List<CartItemResponse> allCartItems = cartService.getAllItem(username);
        if (allCartItems.isEmpty()) {
            throw new WebErrorConfig(ErrorCode.CART_IS_EMPTY);
        }
        List<Long> itemIdsToBuy = orderRequest.getItemsId();
        List<CartItemResponse> itemsToBuy = allCartItems.stream()
                .filter(cartItem -> itemIdsToBuy.contains(cartItem.getId()))
                .collect(Collectors.toList());
        BigDecimal totalPrice = itemsToBuy.stream()
                .map(item -> item.getBookResponse().getPrice()
                        .multiply(new BigDecimal(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        AddressModel addressModel = addressService.getDefaultAddress(username);
        OrderModel newOrder = OrderModel.builder()
                .username(username)
                .totalPrice(totalPrice)
                .addressModel(addressModel)
                .createDate(LocalDateTime.now())
                .build();
        switch (orderRequest.getNamePaymentMethod()) {
            case "COD" -> {
                newOrder.setStatus(OrderStatus.PENDING);
                newOrder.setPaymentMethodId(1);
            }
            case "VNPAY" -> {
                newOrder.setStatus(OrderStatus.AWAITING_PAYMENT);
                newOrder.setPaymentMethodId(2);
            }
            default -> throw new WebErrorConfig(ErrorCode.INVALID_REQUEST);
        }
        OrderModel savedOrder = orderRepository.save(newOrder);
        Long orderId = savedOrder.getId();
        List<OrderItemModel> orderItemModels = itemsToBuy.stream()
                .map(item -> orderItemMapper.tOrderItem(item, orderId))
                .collect(Collectors.toList());
        orderItemRepository.saveAll(orderItemModels);
        cartService.deleteListCartItem(username, itemIdsToBuy);
        return savedOrder;
    }

    public OrderResponse findById(Long id) {
        OrderModel order = orderRepository.findById(id)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.ORDER_NOT_FOUND));
        return orderMapper.toResponse(order);
    }

    @Transactional
    public OrderResponse changeStatus(Long orderId) {
        OrderModel order = orderRepository.findById(orderId)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.ORDER_NOT_FOUND));
        OrderStatus nextStatus = order.getStatus().nextStatus();
        if (nextStatus == null) {
            throw new WebErrorConfig(ErrorCode.INVALID_REQUEST);
        }
        order.setStatus(nextStatus);
        orderRepository.save(order);
        if (order.getStatus() == OrderStatus.DELIVERED) {
            List<OrderItemResponse> listItems = orderMapper.toResponse(order).getItems();
            for (OrderItemResponse item : listItems) {
                BookModel book = bookRepository.findById(item.getBookResponse().getId())
                        .orElseThrow(() -> new WebErrorConfig(ErrorCode.BOOK_NOT_FOUND));
                book.setQuantitySold(book.getQuantitySold() + item.getQuantity());
                book.setStock(book.getStock() - item.getQuantity());
                bookRepository.save(book);
            }
        }
        return orderMapper.toResponse(order);
    }

    @Transactional
    public OrderResponse cancelOrder(Long orderId) {
        OrderModel order = orderRepository.findById(orderId)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.ORDER_NOT_FOUND));
        if (order.getStatus() != OrderStatus.AWAITING_PAYMENT && order.getStatus() != OrderStatus.PENDING) {
            throw new WebErrorConfig(ErrorCode.INVALID_REQUEST);
        }
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
        return orderMapper.toResponse(order);
    }

    //Lấy toàn bộ đơn hàng
    public Page<OrderResponse> getAllOrders(int page, int size) {
        // Tạo Pageable: lấy trang 'page', kích thước 'size', sắp xếp ngày tạo giảm dần (mới nhất lên đầu)
        Pageable pageable = PageRequest.of(page, size, Sort.by("createDate").descending());
        Page<OrderModel> orders = orderRepository.findAll(pageable);
        // Map từ Page<OrderModel> sang Page<OrderResponse>
        return orders.map(orderMapper::toResponse);
    }

    //Lấy đơn hàng  của người dùng
    public Page<OrderResponse> getOrdersByUsername(String username, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createDate").descending());
        Page<OrderModel> orders = orderRepository.findByUsername(username, pageable);
        return orders.map(orderMapper::toResponse);
    }

    // Lấy đơn hàng của nguời dùng theo trạng thái
    public Page<OrderResponse> getOrdersByUsernameAndStatus(String username, String statusStr, int page, int size) {
        OrderStatus status;
        try {
            // Chuyển String (API gửi lên) thành Enum
            status = OrderStatus.valueOf(statusStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new WebErrorConfig(ErrorCode.INVALID_REQUEST);
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by("createDate").descending());
        Page<OrderModel> orders = orderRepository.findByUsernameAndStatus(username, status, pageable);
        return orders.map(orderMapper::toResponse);
    }

    // Lấy toàn bộ đơn hàng theo trạng thái
    public Page<OrderResponse> getOrdersByStatus(String statusStr, int page, int size) {
        OrderStatus status;
        try {
            status = OrderStatus.valueOf(statusStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new WebErrorConfig(ErrorCode.INVALID_REQUEST);
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by("createDate").descending());
        Page<OrderModel> orders = orderRepository.findByStatus(status, pageable);
        return orders.map(orderMapper::toResponse);
    }
}
