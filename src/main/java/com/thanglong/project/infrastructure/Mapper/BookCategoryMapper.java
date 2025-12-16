package com.thanglong.project.infrastructure.Mapper;

import com.thanglong.project.domain.model.BookCategoryModel;
import com.thanglong.project.infrastructure.Entity.BookCategory;
import org.springframework.stereotype.Component;

@Component
public class BookCategoryMapper {

    public BookCategory toEntity(BookCategoryModel model) {
        if (model == null) return null;
        BookCategory entity = new BookCategory();

        entity.setBookId(model.getBookId());
        entity.setCategoryId(model.getCategoryId());
        return entity;
    }

    public BookCategoryModel toModel(BookCategory entity) {
        if (entity == null) return null;
        return BookCategoryModel.builder()
                .id(entity.getId())
                .bookId(entity.getBookId())
                .categoryId(entity.getCategoryId())
                .build();
    }
}