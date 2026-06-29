package com.example.moviesystem.service.impl;

import com.example.moviesystem.dto.EpisodeDto;
import com.example.moviesystem.entity.Episode;
import com.example.moviesystem.entity.Season;
import com.example.moviesystem.exception.ResourceNotFoundException;
import com.example.moviesystem.repository.EpisodeRepository;
import com.example.moviesystem.repository.SeasonRepository;
import com.example.moviesystem.service.EpisodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class EpisodeServiceImpl implements EpisodeService {

    private final EpisodeRepository episodeRepository;
    private final SeasonRepository seasonRepository;

    @Override
    @Transactional(readOnly = true)
    public EpisodeDto getById(String id) {
        Episode episode = episodeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bölüm bulunamadı. ID: " + id));
        return toDto(episode);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EpisodeDto> getBySeason(String seasonId) {
        return episodeRepository.findBySeason_IdOrderByEpisodeNumberAsc(seasonId)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public EpisodeDto create(EpisodeDto dto) {
        Season season = seasonRepository.findById(dto.getSeasonId())
                .orElseThrow(() -> new ResourceNotFoundException("Sezon bulunamadı. ID: " + dto.getSeasonId()));

        Episode episode = Episode.builder()
                .season(season)
                .episodeNumber(dto.getEpisodeNumber())
                .title(dto.getTitle())
                .duration(dto.getDuration())
                .build();

        return toDto(episodeRepository.save(episode));
    }

    @Override
    public EpisodeDto update(String id, EpisodeDto dto) {
        Episode episode = episodeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bölüm bulunamadı. ID: " + id));

        if (!episode.getSeason().getId().equals(dto.getSeasonId())) {
            Season season = seasonRepository.findById(dto.getSeasonId())
                    .orElseThrow(() -> new ResourceNotFoundException("Sezon bulunamadı. ID: " + dto.getSeasonId()));
            episode.setSeason(season);
        }

        episode.setEpisodeNumber(dto.getEpisodeNumber());
        episode.setTitle(dto.getTitle());
        episode.setDuration(dto.getDuration());

        return toDto(episodeRepository.save(episode));
    }

    @Override
    public void delete(String id) {
        Episode episode = episodeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bölüm bulunamadı. ID: " + id));
        episodeRepository.delete(episode);
    }

    private EpisodeDto toDto(Episode episode) {
        return EpisodeDto.builder()
                .id(episode.getId())
                .seasonId(episode.getSeason().getId())
                .episodeNumber(episode.getEpisodeNumber())
                .title(episode.getTitle())
                .duration(episode.getDuration())
                .build();
    }
}

