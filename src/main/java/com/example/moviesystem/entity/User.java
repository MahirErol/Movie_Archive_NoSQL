package com.example.moviesystem.entity;

import lombok.*;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Document(collection = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class User {

    @Id
    @EqualsAndHashCode.Include
    @ToString.Include
    private String id;

    @ToString.Include
    private String username;

    private String email;

    private String password;

    @Builder.Default
    private boolean enabled = true;

    @CreatedDate
    @Field("created_at")
    private LocalDateTime createdAt;

    @DBRef
    @Builder.Default
    private Set<Role> roles = new HashSet<>();

    @DBRef
    @Builder.Default
    private Set<Review> reviews = new HashSet<>();

    @DBRef
    @Builder.Default
    private Set<Favorite> favorites = new HashSet<>();

    @DBRef
    @Builder.Default
    private Set<Watchlist> watchlistEntries = new HashSet<>();
}

