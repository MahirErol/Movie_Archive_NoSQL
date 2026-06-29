package com.example.moviesystem.service;

import com.example.moviesystem.dto.WatchlistDto;

import java.util.List;

public interface WatchlistService {

    WatchlistDto addToWatchlist(String userId, WatchlistDto dto);

    WatchlistDto updateStatus(String userId, String watchlistId, WatchlistDto dto);

    void removeFromWatchlist(String userId, String watchlistId);

    List<WatchlistDto> getUserWatchlist(String userId);

    boolean isInWatchlist(String userId, String contentId);
}

