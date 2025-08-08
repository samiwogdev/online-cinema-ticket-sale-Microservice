package com.samiwogdev.movieService.dao;

import com.samiwogdev.movieService.entity.Director;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DirectorDao extends JpaRepository<Director, Integer> {

    Director getDirectorByDirectorId(int directorId);
}
