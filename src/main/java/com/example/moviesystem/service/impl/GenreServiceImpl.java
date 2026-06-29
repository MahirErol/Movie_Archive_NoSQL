package com.example.moviesystem.service.impl;

import com.example.moviesystem.dto.GenreDto;
import com.example.moviesystem.entity.Genre;
import com.example.moviesystem.exception.DuplicateResourceException;
import com.example.moviesystem.exception.ResourceNotFoundException;
import com.example.moviesystem.repository.GenreRepository;
import com.example.moviesystem.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;

    @Override
    @Transactional(readOnly = true)
    public List<GenreDto> getAll() {
        return genreRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public GenreDto getById(String id) {
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tür bulunamadı. ID: " + id));
        return toDto(genre);
    }

    @Override
    public GenreDto create(GenreDto dto) {
        if (genreRepository.existsByName(dto.getName())) {
            throw new DuplicateResourceException("Bu tür adı zaten kayıtlı.");
        }
        Genre genre = Genre.builder()
                .name(dto.getName())
                .build();
        return toDto(genreRepository.save(genre));
    }

    @Override
    public GenreDto update(String id, GenreDto dto) {
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tür bulunamadı. ID: " + id));

        if (!genre.getName().equalsIgnoreCase(dto.getName())
                && genreRepository.existsByName(dto.getName())) {
            throw new DuplicateResourceException("Bu tür adı zaten kullanımda.");
        }

        genre.setName(dto.getName());
        return toDto(genreRepository.save(genre));
    }

    @Override
    public void delete(String id) {
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tür bulunamadı. ID: " + id));

        genreRepository.delete(genre);
    }

    private GenreDto toDto(Genre genre) {
        return GenreDto.builder()
                .id(genre.getId())
                .name(genre.getName())
                .build();
    }
}

