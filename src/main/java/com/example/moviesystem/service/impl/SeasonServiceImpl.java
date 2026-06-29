package com.example.moviesystem.service.impl;

import com.example.moviesystem.dto.SeasonDto;
import com.example.moviesystem.entity.Content;
import com.example.moviesystem.entity.Season;
import com.example.moviesystem.enums.ContentType;
import com.example.moviesystem.exception.InvalidOperationException;
import com.example.moviesystem.exception.ResourceNotFoundException;
import com.example.moviesystem.repository.ContentRepository;
import com.example.moviesystem.repository.SeasonRepository;
import com.example.moviesystem.service.SeasonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SeasonServiceImpl implements SeasonService {

    private final SeasonRepository seasonRepository;
    private final ContentRepository contentRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SeasonDto> getByContent(String contentId) {
        return seasonRepository.findByContent_IdOrderBySeasonNumberAsc(contentId)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public SeasonDto getById(String id) {
        Season season = seasonRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sezon bulunamadı. ID: " + id));
        return toDto(season);
    }

    @Override
    public SeasonDto create(SeasonDto dto) {
        Content content = contentRepository.findById(dto.getContentId())
                .orElseThrow(() -> new ResourceNotFoundException("İçerik bulunamadı. ID: " + dto.getContentId()));

        if (content.getType() != ContentType.SERIES) {
            throw new InvalidOperationException("Sezonlar sadece dizi (SERIES) tipi içerikler için eklenebilir.");
        }

        Season season = Season.builder()
                .content(content)
                .seasonNumber(dto.getSeasonNumber())
                .build();

        return toDto(seasonRepository.save(season));
    }

    @Override
    public void delete(String id) {
        Season season = seasonRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sezon bulunamadı. ID: " + id));
        seasonRepository.delete(season);
    }

    private SeasonDto toDto(Season season) {
        return SeasonDto.builder()
                .id(season.getId())
                .contentId(season.getContent().getId())
                .seasonNumber(season.getSeasonNumber())
                .build();
    }
}

