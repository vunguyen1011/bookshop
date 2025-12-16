package com.thanglong.project.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

    @Data
    @Builder
    @NoArgsConstructor

    @AllArgsConstructor
    public class BookModel {

        private Integer id;

        private String title;

        private String author;

        private String genre;

        private BigDecimal price;

        private BigDecimal originalPrice;
        private Integer stock;
        private String description;
        private LocalDate publicationDate;

        private String publisher;

        private LocalDateTime createdAt;

        private BigDecimal widthCm;

        private BigDecimal heightCm;

        private Integer numberOfPage;

        private Integer quantitySold;

        private String titleAscii;

        private String authorAscii;

        private BigDecimal rating;

        private Integer reviews;

        private Integer brandId;


        private List<CategoryModel> categories;

    }

