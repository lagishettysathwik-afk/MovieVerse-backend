package com.movieverse.service;

import com.movieverse.dto.request.ReviewRequest;
import com.movieverse.dto.response.PagedResponse;
import com.movieverse.dto.response.ReviewResponse;

import java.util.List;

public interface ReviewService {
    ReviewResponse createReview(ReviewRequest request, String username);
    ReviewResponse updateReview(Long reviewId, ReviewRequest request, String username);
    void deleteReview(Long reviewId, String username);
    PagedResponse<ReviewResponse> getReviewsByMovie(Long movieId, int page, int size);
    List<ReviewResponse> getReviewsByUser(String username);
    void reactToReview(Long reviewId, String reactionType, String username);
}
