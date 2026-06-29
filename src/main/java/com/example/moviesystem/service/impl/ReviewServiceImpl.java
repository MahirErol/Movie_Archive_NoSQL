package com.example.moviesystem.service.impl;

import com.example.moviesystem.dto.ReviewDto;
import com.example.moviesystem.entity.Content;
import com.example.moviesystem.entity.Review;
import com.example.moviesystem.entity.User;
import com.example.moviesystem.exception.DuplicateResourceException;
import com.example.moviesystem.exception.ResourceNotFoundException;
import com.example.moviesystem.exception.UnauthorizedActionException;
import com.example.moviesystem.repository.ContentRepository;
import com.example.moviesystem.repository.ReviewRepository;
import com.example.moviesystem.repository.UserRepository;
import com.example.moviesystem.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ContentRepository contentRepository;

    @Override
    public ReviewDto create(String userId, ReviewDto dto) {
        if (reviewRepository.findByUser_IdAndContent_Id(userId, dto.getContentId()).isPresent()) {
            throw new DuplicateResourceException("Bu içerik için zaten bir yorumunuz mevcut.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Kullanıcı bulunamadı. ID: " + userId));
        Content content = contentRepository.findById(dto.getContentId())
                .orElseThrow(() -> new ResourceNotFoundException("İçerik bulunamadı. ID: " + dto.getContentId()));

        Review review = Review.builder()
                .user(user)
                .content(content)
                .rating(dto.getRating())
                .comment(dto.getComment())
                .build();

        return toDto(reviewRepository.save(review));
    }

    @Override
    public ReviewDto update(String userId, String reviewId, ReviewDto dto) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Yorum bulunamadı. ID: " + reviewId));

        if (!review.getUser().getId().equals(userId)) {
            throw new UnauthorizedActionException("Yalnızca kendi yorumlarınızı güncelleyebilirsiniz.");
        }

        review.setRating(dto.getRating());
        review.setComment(dto.getComment());

        return toDto(reviewRepository.save(review));
    }

    @Override
    public void delete(String userId, String reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Yorum bulunamadı. ID: " + reviewId));

        if (!review.getUser().getId().equals(userId)) {
            throw new UnauthorizedActionException("Yalnızca kendi yorumlarınızı silebilirsiniz.");
        }

        reviewRepository.delete(review);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReviewDto> getByContent(String contentId) {
        return reviewRepository.findByContent_IdOrderByCreatedAtDesc(contentId)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Double getAverageRating(String contentId) {
        var ratings = reviewRepository.findRatingsByContentId(contentId);
        if (ratings.isEmpty()) {
            return null;
        }
        return ratings.stream()
                .mapToInt(Review::getRating)
                .average()
                .getAsDouble();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean hasUserReviewedContent(String userId, String contentId) {
        return reviewRepository.findByUser_IdAndContent_Id(userId, contentId).isPresent();
    }

    private ReviewDto toDto(Review review) {
        return ReviewDto.builder()
                .id(review.getId())
                .userId(review.getUser().getId())
                .username(review.getUser().getUsername())
                .contentId(review.getContent().getId())
                .rating(review.getRating())
                .comment(review.getComment())
                .createdAt(review.getCreatedAt())
                .build();
    }
}

