package com.thanglong.project.domain.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
@Builder
@Data
public class ReviewModel {
    private Long id;
    private Integer bookId;
    private Long orderItemId;// ID của sách được đánh giá
    private String username;     // hoặc userId nếu bạn dùng bảng User
    private Integer rating;      // Điểm đánh giá nguyên (1-5)
    private String comment;      // Nội dung đánh giá
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
