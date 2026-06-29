package com.example.moviesystem.repository;

import com.example.moviesystem.entity.Episode;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface EpisodeRepository extends MongoRepository<Episode, String> {

    List<Episode> findBySeason_IdOrderByEpisodeNumberAsc(String seasonId);
}

