package com.example.moviesystem.service.impl;

import com.example.moviesystem.dto.ContentDto;
import com.example.moviesystem.entity.Content;
import com.example.moviesystem.entity.Genre;
import com.example.moviesystem.enums.ContentType;
import com.example.moviesystem.exception.ResourceNotFoundException;
import com.example.moviesystem.repository.ContentRepository;
import com.example.moviesystem.repository.GenreRepository;
import com.example.moviesystem.service.ContentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ContentServiceImpl implements ContentService {

    private final ContentRepository contentRepository;
    private final GenreRepository genreRepository;

    @Override
    @Transactional(readOnly = true)
    public Page<ContentDto> getAll(Pageable pageable) {
        return contentRepository.findAll(pageable).map(this::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ContentDto> getByType(ContentType type, Pageable pageable) {
        return contentRepository.findByType(type, pageable).map(this::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ContentDto> getByGenre(String genreName, Pageable pageable) {
        return contentRepository.findByGenres_NameIgnoreCase(genreName, pageable).map(this::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ContentDto> searchByTitle(String title, Pageable pageable) {
        return contentRepository.findByTitleContainingIgnoreCase(title, pageable).map(this::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public ContentDto getById(String id) {
        Content content = contentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("İçerik bulunamadı. ID: " + id));
        return toDto(content);
    }

    @Override
    public ContentDto create(ContentDto dto) {
        Content content = new Content();
        updateEntityFromDto(content, dto);
        return toDto(contentRepository.save(content));
    }

    @Override
    public ContentDto update(String id, ContentDto dto) {
        Content content = contentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("İçerik bulunamadı. ID: " + id));
        updateEntityFromDto(content, dto);
        return toDto(contentRepository.save(content));
    }

    @Override
    public void delete(String id) {
        Content content = contentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("İçerik bulunamadı. ID: " + id));
        contentRepository.delete(content);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContentDto> getLatestContents(int limit) {
        return contentRepository.findAll()
                .stream()
                .sorted((c1, c2) -> c2.getCreatedAt().compareTo(c1.getCreatedAt()))
                .limit(limit)
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContentDto> getTopRatedContents(int limit) {
        return contentRepository.findAllByOrderByImdbScoreDesc()
                .stream()
                .limit(limit)
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private void updateEntityFromDto(Content content, ContentDto dto) {
        content.setTitle(dto.getTitle());
        content.setDescription(dto.getDescription());
        content.setReleaseYear(dto.getReleaseYear());
        content.setDuration(dto.getDuration());
        content.setType(dto.getType());
        content.setImdbScore(dto.getImdbScore());
        content.setPosterUrl(dto.getPosterUrl());

        Set<Genre> genres = dto.getGenreIds().stream()
                .map(id -> genreRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Tür bulunamadı. ID: " + id)))
                .collect(Collectors.toSet());
        content.setGenres(genres);
    }

    private ContentDto toDto(Content content) {
        return ContentDto.builder()
                .id(content.getId())
                .title(content.getTitle())
                .description(content.getDescription())
                .releaseYear(content.getReleaseYear())
                .duration(content.getDuration())
                .type(content.getType())
                .imdbScore(content.getImdbScore())
                .posterUrl(content.getPosterUrl())
                .genreIds(
                        content.getGenres().stream()
                                .map(Genre::getId)
                                .collect(Collectors.toSet())
                )
                .build();
    }
}

