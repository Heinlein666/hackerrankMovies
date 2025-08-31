package com.example.hackerrankMovies.controller;

import com.example.hackerrankMovies.model.Movie;
import com.example.hackerrankMovies.service.MovieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService service;

    public MovieController(MovieService service) {
        this.service = service;
    }

    @GetMapping("/search")
    public ResponseEntity<List<Movie>> getAllByTitle(@RequestParam("title") String title) {
        if (title == null || title.isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "'title' query parameter must not be blank");
        }
        List<Movie> movies = service.fetchAllMoviesByTitle(title);
        return ResponseEntity.ok(movies);
    }

    @GetMapping("/{imdbId}")
    public ResponseEntity<Movie> getByImdbId(@PathVariable String imdbId) {
        if (imdbId == null || imdbId.isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "'imdbId' must not be blank");
        }

        Movie movie = service.fetchMovieByImdbId(imdbId);
        if (movie == null) {
            throw new ResponseStatusException(NOT_FOUND, "Movie not found for imdbId=" + imdbId);
        }
        return ResponseEntity.ok(movie);
    }
}

