package com.example.moviesystem.service;

import com.example.moviesystem.dto.EpisodeDto;

import java.util.List;

public interface EpisodeService {

    EpisodeDto getById(String id);

    List<EpisodeDto> getBySeason(String seasonId);

    EpisodeDto create(EpisodeDto dto);

    EpisodeDto update(String id, EpisodeDto dto);

    void delete(String id);
}

