package com.example.moviesystem.service;

import com.example.moviesystem.dto.SeasonDto;

import java.util.List;

public interface SeasonService {

    List<SeasonDto> getByContent(String contentId);

    SeasonDto getById(String id);

    SeasonDto create(SeasonDto dto);

    void delete(String id);
}

