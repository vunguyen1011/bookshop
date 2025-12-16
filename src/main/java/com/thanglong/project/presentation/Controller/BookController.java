package com.thanglong.project.presentation.Controller;

import com.thanglong.project.domain.model.BookModel;
import com.thanglong.project.usecase.DTO.Request.CreateBookRequest;
import com.thanglong.project.usecase.DTO.Response.ApiResponse;
import com.thanglong.project.usecase.DTO.Response.BookResponse;
import com.thanglong.project.usecase.Service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;


    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<BookModel> createBook(@ModelAttribute CreateBookRequest request) throws IOException {
        BookModel createdBook = bookService.createBook(request);
        return ApiResponse.<BookModel>builder()
                .message("Book created successfully")
                .data(createdBook)
                .build();
    }
    @GetMapping
    public ApiResponse<List<BookResponse>> getAllBooks() {
        List<BookResponse> books = bookService.getAll();
        return ApiResponse.<List<BookResponse>>builder()
                .message("All books")
                .data(books)
                .build();

    }
    @GetMapping("/by-category")
    public ApiResponse<List<BookResponse>> getBooksByCategoryId(@RequestParam("categoryId") Integer categoryId) {
        List<BookResponse> books = bookService.getByCategoryId(categoryId);
        return ApiResponse.<List<BookResponse>>builder()
                .message("Books by category ID: " + categoryId)
                .data(books)
                .build();

    }
    @GetMapping("/{bookId}")
    public ApiResponse<BookResponse> getBookById(@PathVariable("bookId") Integer bookId) {
        BookResponse book = bookService.getBookById(bookId);
        return ApiResponse.<BookResponse>builder()
                .message("Book details for ID: " + bookId)
                .data(book)
                .build();
    }
    @GetMapping("/filter_by_price")
    public ApiResponse<List<BookResponse>> getBooksByPriceRange(
                @RequestParam(value = "minPrice", required = false, defaultValue = "0") BigDecimal minPrice,
            @RequestParam(value = "maxPrice", required = false, defaultValue = "100000000000") BigDecimal maxPrice) {

        List<BookResponse> books = bookService.findByPriceRange(minPrice, maxPrice);
        return ApiResponse.<List<BookResponse>>builder()
                .message("Books in price range: " + minPrice + " - " + maxPrice)
                .data(books)
                .build();
    }
    @GetMapping("/search")
    public ApiResponse<List<BookResponse>> searchBooks(@RequestParam("query") String query)
    {
        List<BookResponse> books = bookService.searchBooks(query);
        return ApiResponse.<List<BookResponse>>builder()
                .message("Search results for query: " + query)
                .data(books)
                .build();
    }
    @GetMapping("/link")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Void> linkCategoryToBook(@RequestParam Integer bookId, @RequestParam Integer categoryId){
        bookService.linkCategoryToBook(bookId, categoryId);
        return ApiResponse.<Void>builder()
                .message("Category linked to book successfully")
                .build();

    }
    @DeleteMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Void> deleteBook(@RequestParam Integer bookId){
        bookService.deleteBook(bookId);
        return ApiResponse.<Void>builder()
                .message("Book deleted successfully")
                .build();

    }
    @GetMapping("/brand/{brandId}")
    public ApiResponse<List<BookResponse>> getBooksByBrandId(@PathVariable("brandId") Integer brandId) {
        List<BookResponse> books = bookService.getBooksByBrandId(brandId);
        return ApiResponse.<List<BookResponse>>builder()
                .message("Books by brand ID: " + brandId)
                .data(books)
                .build();
    }

}