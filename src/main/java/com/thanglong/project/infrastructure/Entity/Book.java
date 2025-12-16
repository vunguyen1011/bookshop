package com.thanglong.project.infrastructure.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "books")
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "title", length = 255)
    private String title;

    @Column(name = "author", length = 255)
    private String author;

    @Column(name = "genre", length = 255)
    private String genre;

    @Column(name = "price", precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "original_price", precision = 10, scale = 2)
    private BigDecimal originalPrice;

    @Column(name = "stock")
    private Integer stock;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "publication_date")
    private LocalDate publicationDate;

    @Column(name = "publisher", length = 255)
    private String publisher;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @Column(name = "width_cm", precision = 5, scale = 2)
    private BigDecimal widthCm;
    @Column(name = "height_cm", precision = 5, scale = 2)
    private BigDecimal heightCm;
    @Column(name = "number_of_page")
    private Integer numberOfPage;
    @Column(name = "quantity_sold")
    private Integer quantitySold;
    @Column(name = "title_ascii", length = 255)
    private String titleAscii;
    @Column(name = "author_ascii", length = 255)
    private String authorAscii;
    @Column(name = "rating", precision = 3, scale = 1)
    private BigDecimal rating;
    @Column(name = "reviews")
    private Integer reviews;
    @Column(name = "brand_id")
    private Integer brandId;
    
}