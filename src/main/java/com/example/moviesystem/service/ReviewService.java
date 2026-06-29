package com.example.moviesystem.service;

import com.example.moviesystem.dto.ReviewDto;

import java.util.List;

public interface ReviewService {

    ReviewDto create(String userId, ReviewDto dto);

    ReviewDto update(String userId, String reviewId, ReviewDto dto);

    void delete(String userId, String reviewId);

    List<ReviewDto> getByContent(String contentId);

    Double getAverageRating(String contentId);

    boolean hasUserReviewedContent(String userId, String contentId);
}

