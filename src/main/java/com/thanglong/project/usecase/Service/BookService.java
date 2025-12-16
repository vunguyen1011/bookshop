package com.thanglong.project.usecase.Service;

import com.thanglong.project.domain.ENUM.ErrorCode;
import com.thanglong.project.domain.model.BookModel;
import com.thanglong.project.domain.model.CategoryModel;
import com.thanglong.project.domain.repository.BookCategoryRepository;
import com.thanglong.project.domain.repository.BookRepository;
import com.thanglong.project.domain.repository.CategoryRepository;
import com.thanglong.project.infrastructure.Mapper.BookMapper;
import com.thanglong.project.usecase.DTO.Request.CreateBookRequest;
import com.thanglong.project.usecase.DTO.Response.BookResponse;
import com.thanglong.project.usecase.Exception.WebErrorConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;

    private final BrandService brandService;
    private final ImageService imageService;
    private final BookMapper bookMapper;
    private final BookCategoryRepository bookCategoryRepository;
    public void linkCategoryToBook(Integer bookId, Integer categoryId) {
        var book = bookRepository.findById(bookId)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.BOOK_NOT_FOUND));
        var category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.CATEGORY_NOT_FOUND));
        book.getCategories().add(category);
        bookCategoryRepository.addCategoryToBook(bookId, categoryId);

    }

    public BookModel createBook(CreateBookRequest request) {
        validateBookCreation(request);
        BookModel bookModel = mapRequestToModel(request);
        bookModel.setQuantitySold(0);
        bookModel.setRating(new BigDecimal("0.0"));
        bookModel.setReviews(0);
        BookModel savedBookModel = bookRepository.save(bookModel);
        List<byte[]> fileDataList = convertMultipartFilesToByteArrays(request.getImages());
        imageService.uploadMultipleImagesForBook(fileDataList, savedBookModel.getId());
        return savedBookModel;
    }

    public List<BookResponse> getAll() {
        return bookRepository.findAll().stream()
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<BookResponse> getByCategoryId(Integer categoryId) {
        if(!categoryRepository.existsById(categoryId)) throw  new WebErrorConfig(ErrorCode.CATEGORY_NOT_FOUND);
        List<Integer> bookIds = bookCategoryRepository.findByCategoryId(categoryId).stream()
                .map(data -> data.getBookId())
                .collect(Collectors.toList());
        return bookRepository.findAllById(bookIds).stream()
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
    }

    public BookResponse getBookById(Integer bookId) {
        var book = bookRepository.findById(bookId)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.BOOK_NOT_FOUND));
        return bookMapper.toResponse(book);
    }

    public List<BookResponse> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return bookRepository.findAll().stream()
                .filter(book -> book.getPrice().compareTo(minPrice) >= 0 && book.getPrice().compareTo(maxPrice) <= 0)
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
    }
    public  void addCategoryToBook(Integer bookId, Integer categoryId) {
        if (!bookRepository.existsById(bookId)) {
            throw new WebErrorConfig(ErrorCode.BOOK_NOT_FOUND);
        }
        if (!categoryRepository.existsById(categoryId)) {
            throw new WebErrorConfig(ErrorCode.CATEGORY_NOT_FOUND);
        }
        bookCategoryRepository.addCategoryToBook(bookId, categoryId);
    }
    @Transactional
    public void deleteBook(Integer bookId) {
        if (!bookRepository.existsById(bookId)) {
            throw new WebErrorConfig(ErrorCode.BOOK_NOT_FOUND);
        }
        bookRepository.deleteById(bookId);
        bookCategoryRepository.deleteByBookId(bookId);
        imageService.delteImageByBookId(bookId);
    }


    // Các hàm hỗ trợ riêng biệt
    private void validateBookCreation(CreateBookRequest request) {
        if (request.getTitle() == null || request.getTitle().trim().isEmpty()) {
            throw new WebErrorConfig(ErrorCode.TITLE_REQUIRED);
        }
        if (bookRepository.findByTitle(request.getTitle()).isPresent()) {
            throw new WebErrorConfig(ErrorCode.BOOK_TITLE_ALREADY_EXISTS);
        }
        brandService.getBrandById(request.getBrandId());
        getCategoryModelsFromIds(request.getCategories());
    }


    private BookModel mapRequestToModel(CreateBookRequest request) {
        List<CategoryModel> categoryModels = getCategoryModelsFromIds(request.getCategories());
        return BookModel.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .genre(request.getGenre())
                .price(request.getPrice())
                .originalPrice(request.getOriginalPrice())
                .stock(request.getStock())
                .description(request.getDescription())
//                .imageUrl(request.getImageUrl())
                .publicationDate(request.getPublicationDate())
                .publisher(request.getPublisher())
                .widthCm(request.getWidthCm())
                .heightCm(request.getHeightCm())
                .authorAscii(request.getAuthorAscii())
                .titleAscii(request.getTitleAscii())
                .numberOfPage(request.getNumberOfPage())
                .brandId(request.getBrandId())
                .categories(categoryModels)
                .build();
    }

    private List<CategoryModel> getCategoryModelsFromIds(List<Integer> categoryIds) {
        if (categoryIds == null || categoryIds.isEmpty()) {
            return List.of();
        }
        List<CategoryModel> categories = categoryRepository.findAllById(categoryIds);
        if (categories.size() != categoryIds.size()) {
            throw new WebErrorConfig(ErrorCode.CATEGORY_NOT_FOUND);
        }
        return categories;
    }

    private List<byte[]> convertMultipartFilesToByteArrays(List<MultipartFile> files) {
        if (files == null || files.isEmpty()) {
            return List.of();
        }
        return files.stream().map(file -> {
            try {
                return file.getBytes();
            } catch (IOException e) {
                throw new WebErrorConfig(ErrorCode.IMAGE_PROCESSING_ERROR);
            }
        }).collect(Collectors.toList());
    }
    public List<BookResponse> searchBooks(String keyword) {
        return bookRepository.serachBooks(keyword).stream()
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
    }
    public List<BookResponse> getBooksByBrandId(Integer brandId) {
        return bookRepository.findAll().stream()
                .filter(book -> book.getBrandId().equals(brandId))
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
    }


}