package com.example.moviesystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GenreDto {

    private String id;

    @NotBlank(message = "Tür adı boş olamaz.")
    @Size(max = 50, message = "Tür adı en fazla 50 karakter olabilir.")
    private String name;
}

