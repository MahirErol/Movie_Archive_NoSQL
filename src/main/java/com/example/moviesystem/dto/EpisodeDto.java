package com.example.moviesystem.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EpisodeDto {

    private String id;

    @NotNull(message = "Sezon bilgisi zorunludur.")
    private String seasonId;

    @NotNull(message = "Bölüm numarası zorunludur.")
    @Min(value = 1, message = "Bölüm numarası en az 1 olmalıdır.")
    private Integer episodeNumber;

    @NotBlank(message = "Bölüm başlığı boş olamaz.")
    @Size(max = 200, message = "Bölüm başlığı en fazla 200 karakter olabilir.")
    private String title;

    private Integer duration;
}

