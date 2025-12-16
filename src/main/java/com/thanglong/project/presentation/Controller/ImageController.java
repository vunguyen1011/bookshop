package com.thanglong.project.presentation.Controller;

import com.thanglong.project.domain.model.ImageModel;
import com.thanglong.project.usecase.DTO.Request.UploadImage;
import com.thanglong.project.usecase.DTO.Response.ApiResponse;
import com.thanglong.project.usecase.Service.ImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/images")
public class ImageController {
    private final ImageService imageService;

    @PostMapping("/upload")
    @PreAuthorize("hasRole('ADMIN')")// Đường dẫn rõ ràng hơn
    public ApiResponse<ImageModel> uploadProductImage(
           @ModelAttribute UploadImage uploadImage) throws IOException {

        {
            return ApiResponse.<ImageModel>builder()
                    .data(imageService.uploadImage(uploadImage))
                    .message("upload success.")
                    .build();
        }
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/by-book") // Đường dẫn rõ ràng hơn
    public ApiResponse<List<ImageModel>> getImagesByBookId(@RequestParam("bookId") Integer bookId) {
        List<ImageModel> images = imageService.getImagesByBookId(bookId);
        return ApiResponse.<List<ImageModel>>builder()
                .data(images)
                .message("Images retrieved successfully")
                .build();
    }
    @GetMapping
    public ApiResponse<List<ImageModel>> getAllImages() {
        List<ImageModel> images = imageService.getAllImages();
        return ApiResponse.<List<ImageModel>>builder()
                .data(images)
                .message("All images retrieved successfully")
                .build();
    }
}
