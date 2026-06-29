package com.example.moviesystem.service;

import com.example.moviesystem.dto.GenreDto;

import java.util.List;

public interface GenreService {

    List<GenreDto> getAll();

    GenreDto getById(String id);

    GenreDto create(GenreDto dto);

    GenreDto update(String id, GenreDto dto);

    void delete(String id);
}

