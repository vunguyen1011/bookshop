package com.thanglong.project.domain.ENUM;

import lombok.Getter;

@Getter
public enum OrderStatus {
    CANCELLED("Đã hủy"),
    AWAITING_PAYMENT("Đang chờ thanh toán"),
    PENDING("Chờ xác nhận"),
    PROCESSING("Chờ giao hàng"),
    SHIPPING("Đang giao hàng"),
    DELIVERED("Hoàn thành");

    private final String description;

    OrderStatus(String description) {
        this.description = description;
    }

    public OrderStatus nextStatus() {
        return switch (this) {
            case AWAITING_PAYMENT, PENDING -> PROCESSING;
            case PROCESSING -> SHIPPING;
            case SHIPPING -> DELIVERED;
            default -> null;
        };
    }
}

