package com.BookMyShow.BookMyShow.services;

import com.BookMyShow.BookMyShow.dto.MovieDto;
import com.BookMyShow.BookMyShow.exception.ResourceNotFoundException;
import com.BookMyShow.BookMyShow.model.Movie;
import com.BookMyShow.BookMyShow.respository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    public MovieDto createMovie(MovieDto movieDto) {
        Movie movie = mapToEntity(movieDto);
        Movie savedMovie = movieRepository.save(movie);
        return mapToDto(savedMovie);
    }

    public MovieDto getMovieBYId(Long id) {
         Movie movie = movieRepository.findById(id)
                 .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id " + id));
         return mapToDto(movie);
    }

    public List<MovieDto> getAllMovies() {
        List<Movie> movies = movieRepository.findAll();
        return movies.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<MovieDto> searchMovies(String name) {
        List<Movie> movies = movieRepository.findByTitleContaining(name);
        return movies.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public List<MovieDto> getMovieByLanguage(String language) {
        List<Movie> movies = movieRepository.findByLanguage(language);
        return movies.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public List<MovieDto> getMovieByDirector(String director) {
        List<Movie> movies = movieRepository.findByDirectorContaining(director);
        return movies.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public List<MovieDto> getMovieByGenre(String genre) {
        List<Movie> movies = movieRepository.findByGenre(genre);
        return movies.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public MovieDto updateMovie  (Long id,  MovieDto movieDto) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id " + id));

        movie.setTitle(movieDto.getMovieName());
        movie.setDescription(movieDto.getMovieDescription());
        movie.setLanguage(movieDto.getLanguage());
        movie.setGenre(movieDto.getGenre());
        movie.setDurationMins(movieDto.getDurationMins());
        movie.setReleaseDate(movieDto.getReleaseDate());
        movie.setId(movieDto.getMovieId());
        movie.setDirector(movieDto.getDirector());
        movie.setPosterUrl(movieDto.getPosterUrl());

        Movie updatedMovie = movieRepository.save(movie);

        return mapToDto(updatedMovie);

    }

    public void deleteMovie (Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id " + id));

        movieRepository.delete(movie);
    }

    private MovieDto mapToDto(Movie movie) {
        MovieDto movieDto = new MovieDto();
        movieDto.setMovieId(movie.getId());
        movieDto.setMovieName(movie.getTitle());
        movieDto.setMovieDescription(movie.getDescription());
        movieDto.setGenre(movie.getGenre());
        movieDto.setDirector(movie.getDirector());
        movieDto.setDurationMins(movie.getDurationMins());
        movieDto.setLanguage(movie.getLanguage());
        movieDto.setPosterUrl(movie.getPosterUrl());
        movieDto.setReleaseDate(movie.getReleaseDate());

        return movieDto;

    }

    public Movie mapToEntity(MovieDto movieDto) {

        Movie movie = new Movie();
        movie.setTitle(movieDto.getMovieName());
        movie.setDescription(movieDto.getMovieDescription());
        movie.setLanguage(movieDto.getLanguage());
        movie.setGenre(movieDto.getGenre());
        movie.setDurationMins(movieDto.getDurationMins());
        movie.setReleaseDate(movieDto.getReleaseDate());
        movie.setId(movieDto.getMovieId());
        movie.setDirector(movieDto.getDirector());
        movie.setPosterUrl(movieDto.getPosterUrl());

        return movie;
    }
}
