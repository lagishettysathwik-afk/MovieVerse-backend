package com.movieverse.service.impl;

import com.movieverse.dto.request.ReviewRequest;
import com.movieverse.dto.response.PagedResponse;
import com.movieverse.dto.response.ReviewResponse;
import com.movieverse.exception.ResourceAlreadyExistsException;
import com.movieverse.exception.ResourceNotFoundException;
import com.movieverse.model.*;
import com.movieverse.repository.*;
import com.movieverse.service.ReviewService;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final MovieRepository movieRepository;
    private final UserRepository userRepository;
    private final ReviewReactionRepository reactionRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository,
                             MovieRepository movieRepository,
                             UserRepository userRepository,
                             ReviewReactionRepository reactionRepository) {
        this.reviewRepository = reviewRepository;
        this.movieRepository = movieRepository;
        this.userRepository = userRepository;
        this.reactionRepository = reactionRepository;
    }

    @Override
    public ReviewResponse createReview(ReviewRequest request, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
        Movie movie = movieRepository.findById(request.getMovieId())
                .orElseThrow(() -> new ResourceNotFoundException("Movie", "id", request.getMovieId()));

        if (reviewRepository.existsByUserIdAndMovieId(user.getId(), movie.getId()))
            throw new ResourceAlreadyExistsException("Review already exists for this movie");

        Review review = new Review();
        review.setUser(user);
        review.setMovie(movie);
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        review.setLikesCount(0);
        review.setDislikesCount(0);
        reviewRepository.save(review);

        updateMovieRating(movie);
        return mapToResponse(review);
    }

    @Override
    public ReviewResponse updateReview(Long reviewId, ReviewRequest request, String username) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Review", "id", reviewId));
        if (!review.getUser().getUsername().equals(username))
            throw new IllegalArgumentException("You can only update your own reviews");
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        reviewRepository.save(review);
        updateMovieRating(review.getMovie());
        return mapToResponse(review);
    }

    @Override
    @Transactional
    public void deleteReview(Long reviewId, String username) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Review", "id", reviewId));
        if (!review.getUser().getUsername().equals(username))
            throw new IllegalArgumentException("You can only delete your own reviews");
        Movie movie = review.getMovie();
        reviewRepository.delete(review);
        updateMovieRating(movie);
    }

    @Override
    public PagedResponse<ReviewResponse> getReviewsByMovie(Long movieId, int page, int size) {
        if (!movieRepository.existsById(movieId))
            throw new ResourceNotFoundException("Movie", "id", movieId);
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Review> reviews = reviewRepository.findByMovieId(movieId, pageable);
        List<ReviewResponse> content = reviews.getContent().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
        return new PagedResponse<>(content, reviews.getNumber(), reviews.getSize(),
                reviews.getTotalElements(), reviews.getTotalPages(), reviews.isLast());
    }

    @Override
    public List<ReviewResponse> getReviewsByUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
        return reviewRepository.findByUserId(user.getId()).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void reactToReview(Long reviewId, String reactionType, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Review", "id", reviewId));

        ReviewReaction.ReactionType type = ReviewReaction.ReactionType.valueOf(reactionType.toUpperCase());
        Optional<ReviewReaction> existing = reactionRepository.findByUserIdAndReviewId(user.getId(), reviewId);

        if (existing.isPresent()) {
            ReviewReaction reaction = existing.get();
            if (reaction.getType() == type) {
                reactionRepository.delete(reaction);
                if (type == ReviewReaction.ReactionType.LIKE)
                    review.setLikesCount(Math.max(0, review.getLikesCount() - 1));
                else
                    review.setDislikesCount(Math.max(0, review.getDislikesCount() - 1));
            } else {
                if (type == ReviewReaction.ReactionType.LIKE) {
                    review.setLikesCount(review.getLikesCount() + 1);
                    review.setDislikesCount(Math.max(0, review.getDislikesCount() - 1));
                } else {
                    review.setDislikesCount(review.getDislikesCount() + 1);
                    review.setLikesCount(Math.max(0, review.getLikesCount() - 1));
                }
                reaction.setType(type);
                reactionRepository.save(reaction);
            }
        } else {
            ReviewReaction reaction = new ReviewReaction();
            reaction.setUser(user);
            reaction.setReview(review);
            reaction.setType(type);
            reactionRepository.save(reaction);
            if (type == ReviewReaction.ReactionType.LIKE)
                review.setLikesCount(review.getLikesCount() + 1);
            else
                review.setDislikesCount(review.getDislikesCount() + 1);
        }
        reviewRepository.save(review);
    }

    private void updateMovieRating(Movie movie) {
        List<Review> reviews = reviewRepository.findByMovieId(movie.getId());
        if (reviews.isEmpty()) {
            movie.setAverageRating(0.0);
            movie.setReviewCount(0);
        } else {
            double avg = reviews.stream().mapToInt(Review::getRating).average().orElse(0.0);
            movie.setAverageRating(Math.round(avg * 10.0) / 10.0);
            movie.setReviewCount(reviews.size());
        }
        movieRepository.save(movie);
    }

    private ReviewResponse mapToResponse(Review r) {
        return new ReviewResponse(
                r.getId(),
                r.getMovie().getId(),
                r.getMovie().getTitle(),
                r.getUser().getId(),
                r.getUser().getUsername(),
                r.getRating(),
                r.getComment(),
                r.getLikesCount(),
                r.getDislikesCount(),
                r.getCreatedAt(),
                r.getUpdatedAt()
        );
    }
}
