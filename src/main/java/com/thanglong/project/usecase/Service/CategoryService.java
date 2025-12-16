package com.thanglong.project.usecase.Service;

import com.thanglong.project.domain.ENUM.ErrorCode;
import com.thanglong.project.domain.model.CategoryModel;
import com.thanglong.project.domain.repository.BookCategoryRepository;
import com.thanglong.project.domain.repository.CategoryRepository;
import com.thanglong.project.usecase.DTO.Request.CategoryRequest;
import com.thanglong.project.usecase.Exception.WebErrorConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final BookCategoryRepository bookCategoryRepository;

    public CategoryModel createCategory(CategoryRequest request) {

        // Kiểm tra tên
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new WebErrorConfig(ErrorCode.INVALID_REQUEST_DATA);
        }

        // Kiểm tra trùng tên
        if (categoryRepository.existsByName(request.getName())) {
            throw new WebErrorConfig(ErrorCode.CATEGORY_ALREADY_EXIST);
        }

        // parentId = null → cho phép tạo root
        if (request.getParentId() != null) {
            if (!categoryRepository.existsById(request.getParentId())) {
                throw new WebErrorConfig(ErrorCode.CATEGORY_PARENT_NOT_FOUND);
            }
        }

        CategoryModel category = CategoryModel.builder()
                .name(request.getName())
                .parentId(request.getParentId())
                .build();

        return categoryRepository.save(category);
    }

    public CategoryModel getCategoryById(Integer categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.CATEGORY_NOT_FOUND));
    }

    public List<CategoryModel> getAllCategories() {
        return categoryRepository.findAll();
    }

    public CategoryModel updateCategory(Integer categoryId, CategoryRequest request) {

        CategoryModel existing = getCategoryById(categoryId);

        // Kiểm tra trùng tên (khác tên cũ)
        if (!existing.getName().equals(request.getName()) &&
                categoryRepository.existsByName(request.getName())) {
            throw new WebErrorConfig(ErrorCode.CATEGORY_ALREADY_EXIST);
        }

        // Kiểm tra parentId
        if (request.getParentId() != null) {

            // Tự làm cha của chính mình → lỗi
            if (request.getParentId().equals(categoryId)) {
                throw new WebErrorConfig(ErrorCode.CATEGORY_INVALID_PARENT);
            }

            if (!categoryRepository.existsById(request.getParentId())) {
                throw new WebErrorConfig(ErrorCode.CATEGORY_PARENT_NOT_FOUND);
            }
        }

        existing.setName(request.getName());
        existing.setParentId(request.getParentId());

        return categoryRepository.save(existing);
    }

    @Transactional
    public void deleteCategory(Integer categoryId) {
        getCategoryById(categoryId);

        // Nếu còn category con thì không cho xoá
        if (categoryRepository.existsByParentId(categoryId)) {
            throw new WebErrorConfig(ErrorCode.CATEGORY_HAS_CHILD);
        }

        // Xóa liên kết sách trước
        bookCategoryRepository.deleteByCategoryId(categoryId);

        categoryRepository.deleteById(categoryId);
    }

    public List<CategoryModel> getByParent(Integer categoryId) {
        return categoryRepository.getByParentId(categoryId);
    }
}

