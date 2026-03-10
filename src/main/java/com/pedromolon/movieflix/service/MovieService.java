package com.pedromolon.movieflix.service;

import com.pedromolon.movieflix.dto.request.MovieRequest;
import com.pedromolon.movieflix.dto.response.MovieResponse;
import com.pedromolon.movieflix.exception.ResourceNotFoundException;
import com.pedromolon.movieflix.mapper.MovieMapper;
import com.pedromolon.movieflix.model.Category;
import com.pedromolon.movieflix.model.Movie;
import com.pedromolon.movieflix.model.Streaming;
import com.pedromolon.movieflix.repository.CategoryRepository;
import com.pedromolon.movieflix.repository.MovieRepository;
import com.pedromolon.movieflix.repository.StreamingRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final CategoryRepository categoryRepository;
    private final StreamingRepository streamingRepository;
    private final MovieMapper movieMapper;

    public MovieService(MovieRepository movieRepository, CategoryRepository categoryRepository, StreamingRepository streamingRepository, MovieMapper movieMapper) {
        this.movieRepository = movieRepository;
        this.categoryRepository = categoryRepository;
        this.streamingRepository = streamingRepository;
        this.movieMapper = movieMapper;
    }

    @Transactional(readOnly = true)
    public List<MovieResponse> getAllMovies() {
        return movieRepository.findAll()
                .stream()
                .map(movieMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public MovieResponse getMovieById(Long id) {
        return movieRepository.findById(id)
                .stream()
                .map(movieMapper::toResponse)
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));
    }

    @Transactional
    public MovieResponse saveMovie(MovieRequest request) {
        Movie movie = movieMapper.toEntity(request);
        List<Category> categories = categoryRepository.findAllById(request.categoriesIds());
        List<Streaming> streamings = streamingRepository.findAllById(request.streamingIds());
        movie.setCategories(categories);
        movie.setStreamings(streamings);
        return movieMapper.toResponse(movieRepository.save(movie));
    }

    @Transactional
    public MovieResponse updateMovie(Long id, MovieRequest request) {
        List<Category> categories = categoryRepository.findAllById(request.categoriesIds());
        List<Streaming> streamings = streamingRepository.findAllById(request.streamingIds());

        return movieRepository.findById(id)
                .stream()
                .peek(movie -> {
                    movie.setTitle(request.title());
                    movie.setDescription(request.description());
                    movie.setReleaseDate(request.releaseDate());
                    movie.setRating(request.rating());
                    movie.setCategories(categories);
                    movie.setStreamings(streamings);
                })
                .findFirst()
                .map(movieMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));
    }

    @Transactional
    public void deleteMovie(Long id) {
        if (movieRepository.existsById(id)) {
            movieRepository.deleteById(id);
        } else {
            throw new ResourceNotFoundException("Movie not found");
        }
    }

}
