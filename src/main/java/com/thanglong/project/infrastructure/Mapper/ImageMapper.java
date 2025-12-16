package com.thanglong.project.infrastructure.Mapper;

import com.thanglong.project.domain.model.ImageModel;
import com.thanglong.project.infrastructure.Entity.Image;
import org.springframework.stereotype.Component;

@Component
public class ImageMapper {
    public ImageModel toModel(Image image) {
        return ImageModel.builder()
                .id(image.getId())
                .url(image.getUrl())
                .bookId(image.getBookId())
                .build();
    }
    public Image toEntity(ImageModel imageModel) {
        Image image = new Image();
        image.setUrl(imageModel.getUrl());
        image.setBookId(imageModel.getBookId());
        return image;
    }
}
