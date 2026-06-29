package com.example.moviesystem.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SeasonDto {

    private String id;

    @NotNull(message = "İçerik bilgisi zorunludur.")
    private String contentId;

    @NotNull(message = "Sezon numarası zorunludur.")
    @Min(value = 1, message = "Sezon numarası en az 1 olmalıdır.")
    private Integer seasonNumber;
}

