package com.example.moviesystem.repository;

import com.example.moviesystem.entity.Content;
import com.example.moviesystem.enums.ContentType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ContentRepository extends MongoRepository<Content, String> {

    Page<Content> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    Page<Content> findByType(ContentType type, Pageable pageable);

    Page<Content> findByGenres_NameIgnoreCase(String genreName, Pageable pageable);

    Page<Content> findByTitleContainingIgnoreCaseAndType(String title, ContentType type, Pageable pageable);

    List<Content> findAllByOrderByImdbScoreDesc();
}

