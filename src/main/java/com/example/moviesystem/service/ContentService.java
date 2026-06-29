package com.example.moviesystem.service;

import com.example.moviesystem.dto.ContentDto;
import com.example.moviesystem.enums.ContentType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ContentService {

    Page<ContentDto> getAll(Pageable pageable);

    Page<ContentDto> getByType(ContentType type, Pageable pageable);

    Page<ContentDto> getByGenre(String genreName, Pageable pageable);

    Page<ContentDto> searchByTitle(String title, Pageable pageable);

    ContentDto getById(String id);

    ContentDto create(ContentDto dto);

    ContentDto update(String id, ContentDto dto);

    void delete(String id);

    List<ContentDto> getLatestContents(int limit);

    List<ContentDto> getTopRatedContents(int limit);
}

