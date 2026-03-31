package com.movieverse.dto.request;

import java.time.LocalDate;

public class MovieRequest {

    private String title;
    private String description;
    private String genre;
    private String language;
    private LocalDate releaseDate;
    private String director;
    private String posterUrl;

    public MovieRequest() {}

    public MovieRequest(String title, String description, String genre, String language,
                        LocalDate releaseDate, String director, String posterUrl) {
        this.title = title;
        this.description = description;
        this.genre = genre;
        this.language = language;
        this.releaseDate = releaseDate;
        this.director = director;
        this.posterUrl = posterUrl;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getGenre() { return genre; }
    public String getLanguage() { return language; }
    public LocalDate getReleaseDate() { return releaseDate; }
    public String getDirector() { return director; }
    public String getPosterUrl() { return posterUrl; }

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setLanguage(String language) { this.language = language; }
    public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }
    public void setDirector(String director) { this.director = director; }
    public void setPosterUrl(String posterUrl) { this.posterUrl = posterUrl; }
}
