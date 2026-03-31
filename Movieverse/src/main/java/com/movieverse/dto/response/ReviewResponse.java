package com.movieverse.dto.response;

import java.time.LocalDateTime;

public class ReviewResponse {

    private Long id;
    private Long movieId;
    private String movieTitle;
    private Long userId;
    private String username;
    private Integer rating;
    private String comment;
    private Integer likesCount;
    private Integer dislikesCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ReviewResponse() {}

    public ReviewResponse(Long id, Long movieId, String movieTitle, Long userId, String username,
                          Integer rating, String comment, Integer likesCount, Integer dislikesCount,
                          LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.movieId = movieId;
        this.movieTitle = movieTitle;
        this.userId = userId;
        this.username = username;
        this.rating = rating;
        this.comment = comment;
        this.likesCount = likesCount;
        this.dislikesCount = dislikesCount;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() { return id; }
    public Long getMovieId() { return movieId; }
    public String getMovieTitle() { return movieTitle; }
    public Long getUserId() { return userId; }
    public String getUsername() { return username; }
    public Integer getRating() { return rating; }
    public String getComment() { return comment; }
    public Integer getLikesCount() { return likesCount; }
    public Integer getDislikesCount() { return dislikesCount; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    public void setId(Long id) { this.id = id; }
    public void setMovieId(Long movieId) { this.movieId = movieId; }
    public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setUsername(String username) { this.username = username; }
    public void setRating(Integer rating) { this.rating = rating; }
    public void setComment(String comment) { this.comment = comment; }
    public void setLikesCount(Integer likesCount) { this.likesCount = likesCount; }
    public void setDislikesCount(Integer dislikesCount) { this.dislikesCount = dislikesCount; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
