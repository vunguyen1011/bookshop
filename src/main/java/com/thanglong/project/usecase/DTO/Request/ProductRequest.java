package com.thanglong.project.usecase.DTO.Request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class ProductRequest {

    @NotBlank(message = "Product name is required")
    private String name;

    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Brand ID is required")
    @Min(value = 1, message = "Brand ID must be greater than 0")
    private Integer brandId;

    @NotNull(message = "Category ID is required")
    @Min(value = 1, message = "Category ID must be greater than 0")
    private Integer categoryId;

    @NotNull(message = "Product image is required")
    private MultipartFile image;
}
