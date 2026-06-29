package com.example.moviesystem.service.impl;

import com.example.moviesystem.entity.Content;
import com.example.moviesystem.entity.Favorite;
import com.example.moviesystem.entity.User;
import com.example.moviesystem.exception.DuplicateResourceException;
import com.example.moviesystem.exception.ResourceNotFoundException;
import com.example.moviesystem.repository.ContentRepository;
import com.example.moviesystem.repository.FavoriteRepository;
import com.example.moviesystem.repository.UserRepository;
import com.example.moviesystem.service.FavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class FavoriteServiceImpl implements FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final ContentRepository contentRepository;

    @Override
    public Favorite addFavorite(String userId, String contentId) {
        if (favoriteRepository.existsByUser_IdAndContent_Id(userId, contentId)) {
            throw new DuplicateResourceException("Bu içerik zaten favorilerinizde.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Kullanıcı bulunamadı. ID: " + userId));
        Content content = contentRepository.findById(contentId)
                .orElseThrow(() -> new ResourceNotFoundException("İçerik bulunamadı. ID: " + contentId));

        Favorite favorite = Favorite.builder()
                .user(user)
                .content(content)
                .build();

        return favoriteRepository.save(favorite);
    }

    @Override
    public void removeFavorite(String userId, String contentId) {
        Favorite favorite = favoriteRepository.findByUser_IdAndContent_Id(userId, contentId)
                .orElseThrow(() -> new ResourceNotFoundException("Favori kaydı bulunamadı."));
        favoriteRepository.delete(favorite);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Favorite> getUserFavorites(String userId) {
        return favoriteRepository.findByUser_Id(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isFavorite(String userId, String contentId) {
        return favoriteRepository.existsByUser_IdAndContent_Id(userId, contentId);
    }
}

