package com.samiwogdev.movieService.business.abstracts;

import com.samiwogdev.movieService.entity.Director;
import com.samiwogdev.movieService.entity.dto.DirectorRequestDto;

import java.util.List;

public interface DirectorService {

    List<Director> getall();

    Director getDirectorById(int directorId);

    Director add(DirectorRequestDto directorRequestDto);
}
