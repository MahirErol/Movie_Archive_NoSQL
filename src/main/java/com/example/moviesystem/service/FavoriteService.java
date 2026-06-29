package com.example.moviesystem.service;

import com.example.moviesystem.entity.Favorite;

import java.util.List;

public interface FavoriteService {

    Favorite addFavorite(String userId, String contentId);

    void removeFavorite(String userId, String contentId);

    List<Favorite> getUserFavorites(String userId);

    boolean isFavorite(String userId, String contentId);
}

