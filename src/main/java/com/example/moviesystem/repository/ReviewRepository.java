package com.example.moviesystem.repository;

import com.example.moviesystem.entity.Review;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends MongoRepository<Review, String> {

    List<Review> findByContent_IdOrderByCreatedAtDesc(String contentId);

    Optional<Review> findByUser_IdAndContent_Id(String userId, String contentId);

    @Query(value = "{'content.$id': ?0}", fields = "{'rating': 1}")
    List<Review> findRatingsByContentId(String contentId);

    long countByContent_Id(String contentId);
}

