package com.thanglong.project.usecase.DTO.Request;

import jakarta.validation.constraints.*;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
public class CreateBookRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Author is required")
    private String author;

    @NotBlank(message = "Genre is required")
    private String genre;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private BigDecimal price;

    @DecimalMin(value = "0.0", inclusive = true, message = "Original price cannot be negative")
    private BigDecimal originalPrice;

    @NotNull(message = "Stock is required")
    @Min(value = 0, message = "Stock cannot be negative")
    private Integer stock;

    @NotBlank(message = "Description is required")
    private String description;

    @PastOrPresent(message = "Publication date cannot be in the future")
    private LocalDate publicationDate;

    @NotBlank(message = "Publisher is required")
    private String publisher;

    @DecimalMin(value = "0.0", inclusive = false, message = "Width must be greater than 0")
    private BigDecimal widthCm;

    @DecimalMin(value = "0.0", inclusive = false, message = "Height must be greater than 0")
    private BigDecimal heightCm;

    @NotNull(message = "Number of pages is required")
    @Min(value = 1, message = "Book must have at least one page")
    private Integer numberOfPage;

    @NotNull(message = "Brand ID is required")
    private Integer brandId;

    @NotBlank(message = "Title ASCII is required")
    private String titleAscii;

    @NotBlank(message = "Author ASCII is required")
    private String authorAscii;

    @NotEmpty(message = "At least one category must be selected")
    private List<Integer> categories;

    @NotEmpty(message = "At least one image is required")
    private List<MultipartFile> images;
}
