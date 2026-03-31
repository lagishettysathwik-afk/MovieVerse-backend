package com.movieverse.dto.request;

public class ReviewRequest {

    private Long movieId;
    private Integer rating;
    private String comment;

    public ReviewRequest() {}

    public ReviewRequest(Long movieId, Integer rating, String comment) {
        this.movieId = movieId;
        this.rating = rating;
        this.comment = comment;
    }

    public Long getMovieId() { return movieId; }
    public Integer getRating() { return rating; }
    public String getComment() { return comment; }

    public void setMovieId(Long movieId) { this.movieId = movieId; }
    public void setRating(Integer rating) { this.rating = rating; }
    public void setComment(String comment) { this.comment = comment; }
}
