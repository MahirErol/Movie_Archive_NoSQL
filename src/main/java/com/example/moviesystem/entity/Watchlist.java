package com.example.moviesystem.entity;

import com.example.moviesystem.enums.WatchStatus;
import lombok.*;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;

@Document(collection = "watchlist")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Watchlist {

    @Id
    @EqualsAndHashCode.Include
    @ToString.Include
    private String id;

    @DBRef
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private User user;

    @DBRef
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Content content;

    private WatchStatus status;

    @CreatedDate
    @Field("created_at")
    private LocalDateTime createdAt;
}

