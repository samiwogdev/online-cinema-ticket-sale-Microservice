package com.samiwogdev.movieService.business.abstracts;

import com.samiwogdev.movieService.entity.City;
import com.samiwogdev.movieService.entity.dto.CityRequestDto;

import java.util.List;

public interface CityService {

    List<City> getCitiesByMovieId(int movieId);

    List<City> getall();

    void add(CityRequestDto cityRequestDto);
}
