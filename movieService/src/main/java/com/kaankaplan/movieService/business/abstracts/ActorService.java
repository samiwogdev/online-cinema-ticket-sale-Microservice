package com.samiwogdev.movieService.business.abstracts;

import com.samiwogdev.movieService.entity.Actor;
import com.samiwogdev.movieService.entity.dto.ActorRequestDto;

import java.util.List;

public interface ActorService {

    List<Actor> getActorsByMovieId(int movieId);

    List<Actor> getall();

    void addActors(ActorRequestDto actorRequestDto);
}
