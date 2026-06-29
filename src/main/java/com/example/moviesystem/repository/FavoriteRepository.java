package com.example.moviesystem.repository;

import com.example.moviesystem.entity.Favorite;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface FavoriteRepository extends MongoRepository<Favorite, String> {

    List<Favorite> findByUser_Id(String userId);

    boolean existsByUser_IdAndContent_Id(String userId, String contentId);

    Optional<Favorite> findByUser_IdAndContent_Id(String userId, String contentId);

    long countByUser_Id(String userId);
}

