package com.example.moviesystem.service.impl;

import com.example.moviesystem.dto.WatchlistDto;
import com.example.moviesystem.entity.Content;
import com.example.moviesystem.entity.User;
import com.example.moviesystem.entity.Watchlist;
import com.example.moviesystem.exception.ResourceNotFoundException;
import com.example.moviesystem.repository.ContentRepository;
import com.example.moviesystem.repository.UserRepository;
import com.example.moviesystem.repository.WatchlistRepository;
import com.example.moviesystem.service.WatchlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class WatchlistServiceImpl implements WatchlistService {

    private final WatchlistRepository watchlistRepository;
    private final UserRepository userRepository;
    private final ContentRepository contentRepository;

    @Override
    public WatchlistDto addToWatchlist(String userId, WatchlistDto dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Kullanıcı bulunamadı. ID: " + userId));
        Content content = contentRepository.findById(dto.getContentId())
                .orElseThrow(() -> new ResourceNotFoundException("İçerik bulunamadı. ID: " + dto.getContentId()));

        Watchlist watchlist = watchlistRepository.findByUser_IdAndContent_Id(userId, dto.getContentId())
                .orElse(Watchlist.builder()
                        .user(user)
                        .content(content)
                        .build());

        watchlist.setStatus(dto.getStatus());

        return toDto(watchlistRepository.save(watchlist));
    }

    @Override
    public WatchlistDto updateStatus(String userId, String watchlistId, WatchlistDto dto) {
        Watchlist watchlist = watchlistRepository.findById(watchlistId)
                .orElseThrow(() -> new ResourceNotFoundException("Watchlist kaydı bulunamadı. ID: " + watchlistId));

        if (!watchlist.getUser().getId().equals(userId)) {
            throw new ResourceNotFoundException("Bu watchlist kaydına erişim izniniz yok.");
        }

        watchlist.setStatus(dto.getStatus());
        return toDto(watchlistRepository.save(watchlist));
    }

    @Override
    public void removeFromWatchlist(String userId, String watchlistId) {
        Watchlist watchlist = watchlistRepository.findById(watchlistId)
                .orElseThrow(() -> new ResourceNotFoundException("Watchlist kaydı bulunamadı. ID: " + watchlistId));

        if (!watchlist.getUser().getId().equals(userId)) {
            throw new ResourceNotFoundException("Bu watchlist kaydına erişim izniniz yok.");
        }

        watchlistRepository.delete(watchlist);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WatchlistDto> getUserWatchlist(String userId) {
        return watchlistRepository.findByUser_Id(userId)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isInWatchlist(String userId, String contentId) {
        return watchlistRepository.existsByUser_IdAndContent_Id(userId, contentId);
    }

    private WatchlistDto toDto(Watchlist watchlist) {
        return WatchlistDto.builder()
                .id(watchlist.getId())
                .contentId(watchlist.getContent().getId())
                .contentTitle(watchlist.getContent().getTitle())
                .status(watchlist.getStatus())
                .createdAt(watchlist.getCreatedAt())
                .build();
    }
}

