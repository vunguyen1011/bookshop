package com.thanglong.project.presentation.Controller;

import com.thanglong.project.domain.model.ReviewModel;
import com.thanglong.project.infrastructure.Entity.Review;
import com.thanglong.project.usecase.DTO.Request.ReviewRequest;
import com.thanglong.project.usecase.DTO.Response.ApiResponse;
import com.thanglong.project.usecase.Service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/reviews")
public class ReviewController {
    private  final ReviewService reviewService;
   @PostMapping
    public ApiResponse<ReviewModel> create(@RequestBody ReviewRequest request){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        return ApiResponse.<ReviewModel>builder()
                .data(reviewService.create(request,username))
                .message("Bình luận thành công")
                .build();
    }
    @GetMapping("/book/{bookId}")
    public ApiResponse<Page <ReviewModel>> getReview(
            @PathVariable Integer bookId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ApiResponse.<Page<ReviewModel>>builder()
                .data(reviewService.getByBookId(bookId, page, size))
                .message("Lấy danh sách review thành công")
                .build();
    }

}
