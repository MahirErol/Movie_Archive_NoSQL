package com.example.moviesystem.repository;

import com.example.moviesystem.entity.Season;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface SeasonRepository extends MongoRepository<Season, String> {

    List<Season> findByContent_IdOrderBySeasonNumberAsc(String contentId);
}

