package com.thanglong.project.domain.repository;

import com.thanglong.project.domain.model.ImageModel;

import java.util.List;

public interface ImageRepository {
    ImageModel save(ImageModel imageModel);
    List<ImageModel> findAllByBookId(Integer bookId);
    void delete(Integer id);
    List<ImageModel> findAll();
    void deleteByBookId(Integer bookId);
}
