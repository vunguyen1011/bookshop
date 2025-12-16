package com.thanglong.project.infrastructure.Impl;

import com.thanglong.project.domain.model.BookCategoryModel;
import com.thanglong.project.domain.model.BookModel;
import com.thanglong.project.domain.repository.BookCategoryRepository;
import com.thanglong.project.domain.repository.BookRepository;
import com.thanglong.project.domain.repository.CategoryRepository;
import com.thanglong.project.infrastructure.Entity.Book;
import com.thanglong.project.infrastructure.Mapper.BookMapper;
import com.thanglong.project.infrastructure.repository.BookJpaRepository;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class BookRepositoryImpl implements BookRepository {
    private final BookJpaRepository jpaRepository;
    private final CategoryRepository categoryRepository;
    private final BookCategoryRepository bookCategoryRepository;
    private final BookMapper bookMapper;

    public static Specification<Book> buildGeneralSearch(String keyword) {
        return (root, query, builder) -> {
            if (keyword == null || keyword.isBlank()) {
                return null;
            }
            String searchPattern = "%" + keyword.toLowerCase() + "%";
            Predicate titleMatch = builder.like(builder.lower(root.get("title")), searchPattern);
            Predicate authorMatch = builder.like(builder.lower(root.get("author")), searchPattern);
            Predicate genreMatch = builder.like(builder.lower(root.get("genre")), searchPattern);
            Predicate finalOrPredicate = builder.or(titleMatch, authorMatch, genreMatch);
            return finalOrPredicate;
        };
    }

    @Override
    public Optional<BookModel> findByTitle(String title) {
        return jpaRepository.findByTitle(title)
                .map(entity -> bookMapper.toModel(entity, bookCategoryRepository.findCategoriesByBookId(entity.getId())));
    }

    @Override
    public BookModel save(BookModel model) {
        Book entity = bookMapper.toEntity(model);

        if (model.getCategories() == null) {
            model.setCategories(Collections.emptyList());
        }

        Book savedEntity = jpaRepository.save(entity);

        // Chỉ cập nhật category nếu có thay đổi
        List<Integer> oldCategoryIds = bookCategoryRepository.findCategoriesByBookId(savedEntity.getId())
                .stream().map(c -> c.getId()).toList();
        List<Integer> newCategoryIds = model.getCategories().stream().map(c -> c.getId()).toList();

        if (!oldCategoryIds.equals(newCategoryIds)) {
            bookCategoryRepository.unlinkAllCategoriesFromBook(savedEntity.getId());
            bookCategoryRepository.linkCategoriesToBook(savedEntity.getId(), model.getCategories());
        }

        return bookMapper.toModel(savedEntity, bookCategoryRepository.findCategoriesByBookId(savedEntity.getId()));
    }

    @Override
    public Optional<BookModel> findById(Integer id) {
        return jpaRepository.findById(id)
                .map(entity -> bookMapper.toModel(entity, bookCategoryRepository.findCategoriesByBookId(entity.getId()))); // ⭐️ Sử dụng Mapper
    }

    @Override
    public List<BookModel> findAll() {
        return jpaRepository.findAll().stream()
                .map(entity -> bookMapper.toModel(entity, bookCategoryRepository.findCategoriesByBookId(entity.getId()))) // ⭐️ Sử dụng Mapper
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteById(Integer id) {
        bookCategoryRepository.unlinkAllCategoriesFromBook(id);
        jpaRepository.deleteById(id);
    }

    @Override
    public List<BookModel> findByCategoryId(Integer categoryId) {
        List<BookCategoryModel> links = bookCategoryRepository.findByCategoryId(categoryId);
        List<Integer> bookIds = links.stream()
                .map(BookCategoryModel::getBookId)
                .toList();
        return findAllById(bookIds);
    }

    @Override
    public List<BookModel> findAllById(List<Integer> ids) {
        return jpaRepository.findAllById(ids).stream()
                .map(entity -> bookMapper.toModel(entity, bookCategoryRepository.findCategoriesByBookId(entity.getId()))) // ⭐️ Sử dụng Mapper
                .collect(Collectors.toList());
    }

    @Override
    public List<BookModel> serachBooks(String keyword) {
        Specification<Book> spec = buildGeneralSearch(keyword);
        return jpaRepository.findAll(spec).stream()
                .map(entity -> bookMapper.toModel(entity, bookCategoryRepository.findCategoriesByBookId(entity.getId()))) // ⭐️ Sử dụng Mapper
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsById(Integer id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public void deleteByBrandId(Integer brandId) {
        List<BookModel> books = jpaRepository.findAllByBrandId(brandId).stream()
                .map(entity -> bookMapper.toModel(entity, bookCategoryRepository.findCategoriesByBookId(entity.getId()))) // ⭐️ Sử dụng Mapper
                .collect(Collectors.toList());
        for (BookModel book : books) {
            bookCategoryRepository.unlinkAllCategoriesFromBook(book.getId());
            jpaRepository.deleteById(book.getId());
        }
    }
}