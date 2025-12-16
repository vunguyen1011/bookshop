package com.thanglong.project.infrastructure.Mapper;

import com.thanglong.project.domain.ENUM.ErrorCode;
import com.thanglong.project.domain.model.BookModel;
import com.thanglong.project.domain.model.CategoryModel;
import com.thanglong.project.domain.model.ImageModel;
import com.thanglong.project.domain.repository.BrandRepository;
import com.thanglong.project.domain.repository.ImageRepository;
import com.thanglong.project.infrastructure.Entity.Book;
import com.thanglong.project.usecase.DTO.Response.BookResponse;
import com.thanglong.project.usecase.Exception.WebErrorConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Collections;

@Component
@RequiredArgsConstructor
public class BookMapper {
    private final CategoryMapper categoryMapper;
    private final BrandRepository brandRepository;
    private final ImageRepository imageRepository;

    public BookModel toModel(Book entity, List<CategoryModel> categories) {
        if (entity == null) {
            return null;
        }
        return BookModel.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .author(entity.getAuthor())
                .genre(entity.getGenre())
                .price(entity.getPrice())
                .originalPrice(entity.getOriginalPrice())
                .stock(entity.getStock())
                .description(entity.getDescription())
                .publicationDate(entity.getPublicationDate())
                .publisher(entity.getPublisher())
                .createdAt(entity.getCreatedAt())
                .widthCm(entity.getWidthCm())
                .heightCm(entity.getHeightCm())
                .numberOfPage(entity.getNumberOfPage())
                .quantitySold(entity.getQuantitySold())
                .titleAscii(entity.getTitleAscii())
                .authorAscii(entity.getAuthorAscii())
                .rating(entity.getRating())
                .reviews(entity.getReviews())
                .brandId(entity.getBrandId())
                .categories(categories != null ? categories : Collections.emptyList())
                .build();
    }

    public Book toEntity(BookModel model) {
        if (model == null) {
            return null;
        }
        Book entity = new Book();
        entity.setId(model.getId());
        entity.setTitle(model.getTitle());
        entity.setAuthor(model.getAuthor());
        entity.setGenre(model.getGenre());
        entity.setPrice(model.getPrice());
        entity.setOriginalPrice(model.getOriginalPrice());
        entity.setStock(model.getStock());
        entity.setDescription(model.getDescription());
        entity.setPublicationDate(model.getPublicationDate());
        entity.setPublisher(model.getPublisher());
        entity.setWidthCm(model.getWidthCm());
        entity.setHeightCm(model.getHeightCm());
        entity.setNumberOfPage(model.getNumberOfPage());
        entity.setQuantitySold(model.getQuantitySold());
        entity.setTitleAscii(model.getTitleAscii());
        entity.setAuthorAscii(model.getAuthorAscii());
        entity.setRating(model.getRating());
        entity.setReviews(model.getReviews());
        entity.setBrandId(model.getBrandId());
        return entity;
    }

    public BookResponse toResponse(BookModel bookModel) {
        var brandModel = brandRepository.findById(bookModel.getBrandId())
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.BRAND_NOT_FOUND));
        List<String> imageUrls = imageRepository.findAllByBookId(bookModel.getId())
                .stream()
                .map(ImageModel::getUrl)
                .toList();
        return BookResponse.builder()
                .id(bookModel.getId())
                .createdAt(bookModel.getCreatedAt())
                .totalSold(bookModel.getQuantitySold())
                .rating(bookModel.getRating())
                .reviews(bookModel.getReviews())
                .title(bookModel.getTitle())
                .author(bookModel.getAuthor())
                .genre(bookModel.getGenre())
                .description(bookModel.getDescription())
                .publicationDate(bookModel.getPublicationDate())
                .publisher(bookModel.getPublisher())
                .numberOfPage(bookModel.getNumberOfPage())
                .price(bookModel.getPrice())
                .originalPrice(bookModel.getOriginalPrice())
                .stock(bookModel.getStock())
                .widthCm(bookModel.getWidthCm())
                .heightCm(bookModel.getHeightCm())
                .titleAscii(bookModel.getTitleAscii())
                .authorAscii(bookModel.getAuthorAscii())
                .categories(bookModel.getCategories())
                .brand(brandModel) // Cần map từ brandId sang BrandModel nếu cần
                .images(imageUrls) // Cần lấy danh sách URL ảnh nếu có
                .build();
    }

}
