package com.thanglong.project.infrastructure.Impl;


import com.thanglong.project.domain.model.ImageModel;
import com.thanglong.project.domain.repository.ImageRepository;
import com.thanglong.project.infrastructure.Mapper.ImageMapper;
import com.thanglong.project.infrastructure.repository.ImageJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ImageRepositoryImpl implements ImageRepository {
    private final ImageJpaRepository imageJpaRepository;
    private final ImageMapper imageMapper;
    @Override
    public ImageModel save(ImageModel imageModel) {
        var entity = imageMapper.toEntity(imageModel);
        var savedEntity = imageJpaRepository.save(entity);
        return imageMapper.toModel(savedEntity);
    }

    @Override
    public List<ImageModel> findAllByBookId(Integer bookId) {
        return  imageJpaRepository.findAll().stream()
                .filter(imageEntity -> imageEntity.getBookId().equals(bookId))
                .map(imageMapper::toModel)
                .toList();
    }
    @Override
    public void delete(Integer id) {
        imageJpaRepository.deleteById(id);
    }

    @Override
    public List<ImageModel> findAll() {
        return imageJpaRepository.findAll().stream()
                .map(imageMapper::toModel)
                .toList();
    }

    @Override
    public void deleteByBookId(Integer bookId) {
        List<ImageModel> images = findAllByBookId(bookId);
        for (ImageModel image : images) {
            delete(image.getId());
        }
    }
}
