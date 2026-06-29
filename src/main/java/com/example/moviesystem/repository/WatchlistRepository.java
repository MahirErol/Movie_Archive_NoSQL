package com.example.moviesystem.repository;

import com.example.moviesystem.entity.Watchlist;
import com.example.moviesystem.enums.WatchStatus;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface WatchlistRepository extends MongoRepository<Watchlist, String> {

    List<Watchlist> findByUser_Id(String userId);

    boolean existsByUser_IdAndContent_Id(String userId, String contentId);

    Optional<Watchlist> findByUser_IdAndContent_Id(String userId, String contentId);

    List<Watchlist> findByUser_IdAndStatus(String userId, WatchStatus status);
}

