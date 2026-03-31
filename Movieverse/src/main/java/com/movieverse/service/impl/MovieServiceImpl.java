package com.movieverse.service.impl;

import com.movieverse.dto.request.MovieRequest;
import com.movieverse.dto.response.MovieResponse;
import com.movieverse.dto.response.PagedResponse;
import com.movieverse.exception.ResourceNotFoundException;
import com.movieverse.model.Movie;
import com.movieverse.repository.MovieRepository;
import com.movieverse.service.MovieService;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;
    private final ModelMapper modelMapper;

    public MovieServiceImpl(MovieRepository movieRepository, ModelMapper modelMapper) {
        this.movieRepository = movieRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public PagedResponse<MovieResponse> getAllMovies(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Movie> movies = movieRepository.findAll(pageable);
        return mapToPagedResponse(movies);
    }

    @Override
    public PagedResponse<MovieResponse> searchMovies(String title, String genre,
                                                     String language, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Movie> movies = movieRepository.searchMovies(
                (title != null && title.isBlank()) ? null : title,
                (genre != null && genre.isBlank()) ? null : genre,
                (language != null && language.isBlank()) ? null : language,
                pageable);
        return mapToPagedResponse(movies);
    }

    @Override
    public MovieResponse getMovieById(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie", "id", id));
        return modelMapper.map(movie, MovieResponse.class);
    }

    @Override
    public MovieResponse createMovie(MovieRequest request) {
        Movie movie = modelMapper.map(request, Movie.class);
        movie.setAverageRating(0.0);
        movie.setReviewCount(0);
        return modelMapper.map(movieRepository.save(movie), MovieResponse.class);
    }

    @Override
    public MovieResponse updateMovie(Long id, MovieRequest request) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie", "id", id));
        modelMapper.map(request, movie);
        return modelMapper.map(movieRepository.save(movie), MovieResponse.class);
    }

    @Override
    public void deleteMovie(Long id) {
        if (!movieRepository.existsById(id))
            throw new ResourceNotFoundException("Movie", "id", id);
        movieRepository.deleteById(id);
    }

    @Override
    public List<String> getAllGenres() {
        return movieRepository.findAllGenres();
    }

    @Override
    public List<String> getAllLanguages() {
        return movieRepository.findAllLanguages();
    }

    private PagedResponse<MovieResponse> mapToPagedResponse(Page<Movie> page) {
        List<MovieResponse> content = page.getContent().stream()
                .map(m -> modelMapper.map(m, MovieResponse.class))
                .collect(Collectors.toList());
        return new PagedResponse<>(content, page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages(), page.isLast());
    }
}
