package com.example.moviesystem.entity;

import lombok.*;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.HashSet;
import java.util.Set;

@Document(collection = "seasons")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Season {

    @Id
    @EqualsAndHashCode.Include
    @ToString.Include
    private String id;

    @DBRef
    private Content content;

    @Field("season_number")
    private Integer seasonNumber;

    @DBRef
    @Builder.Default
    private Set<Episode> episodes = new HashSet<>();
}

