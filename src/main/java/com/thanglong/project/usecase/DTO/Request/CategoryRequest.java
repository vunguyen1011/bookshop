package com.thanglong.project.usecase.DTO.Request;

import lombok.Data;

@Data
public class CategoryRequest {
    private String name;
    private Integer parentId;
}
