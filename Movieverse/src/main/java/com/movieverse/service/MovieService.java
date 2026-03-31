package com.movieverse.service;

import com.movieverse.dto.request.MovieRequest;
import com.movieverse.dto.response.MovieResponse;
import com.movieverse.dto.response.PagedResponse;

import java.util.List;

public interface MovieService {
    PagedResponse<MovieResponse> getAllMovies(int page, int size, String sortBy, String sortDir);
    PagedResponse<MovieResponse> searchMovies(String title, String genre, String language, int page, int size);
    MovieResponse getMovieById(Long id);
    MovieResponse createMovie(MovieRequest request);
    MovieResponse updateMovie(Long id, MovieRequest request);
    void deleteMovie(Long id);
    List<String> getAllGenres();
    List<String> getAllLanguages();
}
