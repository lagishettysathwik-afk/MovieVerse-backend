package com.movieverse.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class MovieResponse {

    private Long id;
    private String title;
    private String description;
    private String genre;
    private String language;
    private LocalDate releaseDate;
    private String director;
    private String posterUrl;
    private Double averageRating;
    private Integer reviewCount;
    private LocalDateTime createdAt;

    public MovieResponse() {}

    public MovieResponse(Long id, String title, String description, String genre, String language,
                         LocalDate releaseDate, String director, String posterUrl,
                         Double averageRating, Integer reviewCount, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.genre = genre;
        this.language = language;
        this.releaseDate = releaseDate;
        this.director = director;
        this.posterUrl = posterUrl;
        this.averageRating = averageRating;
        this.reviewCount = reviewCount;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getGenre() { return genre; }
    public String getLanguage() { return language; }
    public LocalDate getReleaseDate() { return releaseDate; }
    public String getDirector() { return director; }
    public String getPosterUrl() { return posterUrl; }
    public Double getAverageRating() { return averageRating; }
    public Integer getReviewCount() { return reviewCount; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setLanguage(String language) { this.language = language; }
    public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }
    public void setDirector(String director) { this.director = director; }
    public void setPosterUrl(String posterUrl) { this.posterUrl = posterUrl; }
    public void setAverageRating(Double averageRating) { this.averageRating = averageRating; }
    public void setReviewCount(Integer reviewCount) { this.reviewCount = reviewCount; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
