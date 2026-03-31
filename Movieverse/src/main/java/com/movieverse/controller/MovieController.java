package com.movieverse.controller;

import com.movieverse.dto.request.MovieRequest;
import com.movieverse.dto.response.ApiResponse;
import com.movieverse.dto.response.MovieResponse;
import com.movieverse.dto.response.PagedResponse;
import com.movieverse.service.MovieService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "*") // ✅ ADDED (IMPORTANT)
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponse<MovieResponse>>> getAllMovies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return ResponseEntity.ok(ApiResponse.success("Movies fetched",
                movieService.getAllMovies(page, size, sortBy, sortDir)));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<PagedResponse<MovieResponse>>> searchMovies(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String language,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success("Search results",
                movieService.searchMovies(title, genre, language, page, size)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<MovieResponse>> getMovieById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Movie fetched", movieService.getMovieById(id)));
    }

    // ✅ USER ADDS MOVIE FROM WEBSITE
    @PostMapping
    public ResponseEntity<ApiResponse<MovieResponse>> createMovie(@RequestBody MovieRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Movie created", movieService.createMovie(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<MovieResponse>> updateMovie(
            @PathVariable Long id, @RequestBody MovieRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Movie updated", movieService.updateMovie(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
        return ResponseEntity.ok(ApiResponse.success("Movie deleted"));
    }

    @GetMapping("/genres")
    public ResponseEntity<ApiResponse<List<String>>> getAllGenres() {
        return ResponseEntity.ok(ApiResponse.success("Genres fetched", movieService.getAllGenres()));
    }

    @GetMapping("/languages")
    public ResponseEntity<ApiResponse<List<String>>> getAllLanguages() {
        return ResponseEntity.ok(ApiResponse.success("Languages fetched", movieService.getAllLanguages()));
    }
}