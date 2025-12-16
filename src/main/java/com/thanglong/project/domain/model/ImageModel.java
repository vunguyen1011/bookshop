package com.thanglong.project.domain.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ImageModel {
    private Integer id;
    private String url;
    private Integer bookId;
}
