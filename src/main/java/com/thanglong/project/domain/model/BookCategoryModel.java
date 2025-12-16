package com.thanglong.project.domain.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookCategoryModel {
    private Long id;
    private Integer bookId;
    private Integer categoryId;

}
