package com.thanglong.project.usecase.DTO.Response;

import com.thanglong.project.domain.model.BrandModel;
import com.thanglong.project.domain.model.CategoryModel;
import com.thanglong.project.domain.model.ImageModel;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class BookResponse {
    private Integer id;
    private LocalDateTime createdAt;
    private Integer totalSold;
    private BigDecimal rating;
    private Integer reviews;

    // Thông tin cơ bản
    private String title;
    private String author;
    private String genre;
    private String description;
    private LocalDate publicationDate;
    private String publisher;
    private Integer numberOfPage;

    // Thông tin giá & tồn kho
    private BigDecimal price;
    private BigDecimal originalPrice;
    private Integer stock;

    // Kích thước
    private BigDecimal widthCm;
    private BigDecimal heightCm;

    // SEO & Tìm kiếm
    private String titleAscii;
    private String authorAscii;

    // Mối quan hệ đã xử lý
    private BrandModel brand; // Tên gọn
    private List<CategoryModel> categories;
    private List<String> images; // Danh sách URL ảnh
}