package com.example.moviesystem.entity;

import com.example.moviesystem.enums.ContentType;
import lombok.*;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Document(collection = "contents")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Content {

    @Id
    @EqualsAndHashCode.Include
    @ToString.Include
    private String id;

    @ToString.Include
    private String title;

    private String description;

    @Field("release_year")
    private Integer releaseYear;

    private Integer duration;

    private ContentType type;

    @Field("imdb_score")
    private Double imdbScore;

    @Field("poster_url")
    private String posterUrl;

    @CreatedDate
    @Field("created_at")
    private LocalDateTime createdAt;

    @DBRef
    @Builder.Default
    private Set<Genre> genres = new HashSet<>();

    @DBRef
    @Builder.Default
    private Set<Review> reviews = new HashSet<>();

    @DBRef
    @Builder.Default
    private Set<Favorite> favorites = new HashSet<>();

    @DBRef
    @Builder.Default
    private Set<Watchlist> watchlistEntries = new HashSet<>();

    @DBRef
    @Builder.Default
    private Set<Season> seasons = new HashSet<>();
}

