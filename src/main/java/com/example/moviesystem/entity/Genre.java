package com.example.moviesystem.entity;

import lombok.*;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.HashSet;
import java.util.Set;

@Document(collection = "genres")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Genre {

    @Id
    @EqualsAndHashCode.Include
    @ToString.Include
    private String id;

    @ToString.Include
    private String name;

    @DBRef
    @Builder.Default
    private Set<Content> contents = new HashSet<>();
}

