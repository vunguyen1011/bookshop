package com.thanglong.project.presentation.Controller;

import com.thanglong.project.domain.model.CategoryModel;
import com.thanglong.project.usecase.DTO.Request.CategoryRequest;
import com.thanglong.project.usecase.DTO.Response.ApiResponse;
import com.thanglong.project.usecase.Service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories") // <-- Đường dẫn gốc
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    // == CREATE (POST /categories) ==
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<CategoryModel> createCategory(@RequestBody CategoryRequest request) {
        CategoryModel categoryModel = categoryService.createCategory(request);

        return ApiResponse.<CategoryModel>builder()
                .code(201) // 201 Created
                .data(categoryModel)
                .message("Create category successfully")
                .build();
    }


    @GetMapping("/{categoryId}")

    public ApiResponse<CategoryModel> getCategoryById(@PathVariable Integer categoryId) {
        CategoryModel categoryModel = categoryService.getCategoryById(categoryId);
        return ApiResponse.<CategoryModel>builder()
                .code(200)
                .data(categoryModel)
                .message("Get category successfully")
                .build();
    }

    // == READ (GET /categories) ==
    @GetMapping
    public ApiResponse<List<CategoryModel>> getAllCategories() {
        List<CategoryModel> categories = categoryService.getAllCategories();
        return ApiResponse.<List<CategoryModel>>builder()
                .code(200)
                .data(categories)
                .message("Get all categories successfully")
                .build();
    }

    // == UPDATE (PUT /categories/{categoryId}) ==
    @PutMapping("/{categoryId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<CategoryModel> updateCategory(
            @PathVariable Integer categoryId,
            @RequestBody CategoryRequest request) {

        // Gọi service chỉ với 'name', theo 'CategoryService' đã tạo
        CategoryModel updatedCategory = categoryService.updateCategory(categoryId, request);

        return ApiResponse.<CategoryModel>builder()
                .code(200)
                .data(updatedCategory)
                .message("Update category successfully")
                .build();
    }

    @DeleteMapping("/{categoryId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<String> deleteCategory(@PathVariable Integer categoryId) {
        categoryService.deleteCategory(categoryId);
        return ApiResponse.<String>builder()
                .code(200)
                // Không cần data khi xóa
                .message("Delete category successfully")
                .build();
    }
    @GetMapping("/parent/{categoryId}")
    public ApiResponse<List<CategoryModel>> getByCategoryParent(@PathVariable Integer categoryId){
        return ApiResponse.<List<CategoryModel>>builder()
                .data(categoryService.getByParent(categoryId))
                .message("Lấy category theo parentId thành công")
                .build();
            }


}
