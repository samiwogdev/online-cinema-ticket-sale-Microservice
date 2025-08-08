package com.samiwogdev.movieService.business.abstracts;

import com.samiwogdev.movieService.entity.MovieImage;
import com.samiwogdev.movieService.entity.dto.ImageRequestDto;


public interface MovieImageService {

    MovieImage addMovieImage(ImageRequestDto imageRequestDto);
}
