package com.samiwogdev.movieService.business.abstracts;

import com.samiwogdev.movieService.entity.Movie;
import com.samiwogdev.movieService.entity.dto.MovieRequestDto;
import com.samiwogdev.movieService.entity.dto.MovieResponseDto;

import java.util.List;

public interface MovieService {

    List<MovieResponseDto> getAllDisplayingMoviesInVision();

    List<MovieResponseDto> getAllComingSoonMovies();

    MovieResponseDto getMovieByMovieId(int movieId);

    Movie getMovieById(int movieId);

    Movie addMovie(MovieRequestDto movieRequestDto);
}
