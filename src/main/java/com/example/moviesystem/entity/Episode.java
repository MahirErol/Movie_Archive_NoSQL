package com.example.moviesystem.entity;

import lombok.*;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "episodes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Episode {

    @Id
    @EqualsAndHashCode.Include
    @ToString.Include
    private String id;

    @DBRef
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Season season;

    @Field("episode_number")
    private Integer episodeNumber;

    @ToString.Include
    private String title;

    private Integer duration;
}

