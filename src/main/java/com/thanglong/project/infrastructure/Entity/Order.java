    package com.thanglong.project.infrastructure.Entity;


    import com.thanglong.project.domain.ENUM.OrderStatus;
    import jakarta.persistence.*;
    import lombok.AllArgsConstructor;
    import lombok.Data;
    import lombok.NoArgsConstructor;

    import java.math.BigDecimal;
    import java.time.LocalDateTime;


    @Data // Tự động tạo Getter, Setter, toString(), equals(), hashCode()
    @NoArgsConstructor // Tự động tạo constructor không tham số
    @AllArgsConstructor // Tự động tạo constructor với tất cả tham số
    @Entity
    @Table(name = "orders")
    public class Order {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String  username;
        @Column(name = "total_price", nullable = false, precision = 19, scale = 4)
        private BigDecimal totalPrice;
        @Column(name = "create_Date", nullable = false)
        private LocalDateTime createDate;
        private OrderStatus status;
        private Integer paymentMethodId;
        private String voucherCode;
        @Column(name = "discount_amount", precision = 19, scale = 4)
        private BigDecimal discountAmount;

        private  Long addressId;
    }
