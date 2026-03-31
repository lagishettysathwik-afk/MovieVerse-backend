package com.movieverse.controller;

import com.movieverse.dto.request.ReviewRequest;
import com.movieverse.dto.response.ApiResponse;
import com.movieverse.dto.response.PagedResponse;
import com.movieverse.dto.response.ReviewResponse;
import com.movieverse.service.ReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ReviewResponse>> createReview(
            @RequestBody ReviewRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Review created",
                        reviewService.createReview(request, userDetails.getUsername())));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ReviewResponse>> updateReview(
            @PathVariable Long id,
            @RequestBody ReviewRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.success("Review updated",
                reviewService.updateReview(id, request, userDetails.getUsername())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteReview(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        reviewService.deleteReview(id, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Review deleted"));
    }

    @GetMapping("/movie/{movieId}")
    public ResponseEntity<ApiResponse<PagedResponse<ReviewResponse>>> getReviewsByMovie(
            @PathVariable Long movieId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success("Reviews fetched",
                reviewService.getReviewsByMovie(movieId, page, size)));
    }

    @GetMapping("/my")
    public ResponseEntity<ApiResponse<List<ReviewResponse>>> getMyReviews(
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.success("Your reviews",
                reviewService.getReviewsByUser(userDetails.getUsername())));
    }

    @PostMapping("/{id}/react")
    public ResponseEntity<ApiResponse<Void>> reactToReview(
            @PathVariable Long id,
            @RequestParam String type,
            @AuthenticationPrincipal UserDetails userDetails) {
        reviewService.reactToReview(id, type, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Reaction recorded"));
    }
}
