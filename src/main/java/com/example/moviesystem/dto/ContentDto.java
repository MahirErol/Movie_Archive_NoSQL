package com.example.moviesystem.dto;

import com.example.moviesystem.enums.ContentType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContentDto {

    private String id;

    @NotBlank(message = "Başlık boş olamaz.")
    @Size(max = 200, message = "Başlık en fazla 200 karakter olabilir.")
    private String title;

    @Size(max = 5000, message = "Açıklama en fazla 5000 karakter olabilir.")
    private String description;

    private Integer releaseYear;

    private Integer duration;

    @NotNull(message = "İçerik tipi (film/dizi) seçilmelidir.")
    private ContentType type;

    @Min(value = 1, message = "IMDB puanı 1 ile 10 arasında olmalıdır.")
    @Max(value = 10, message = "IMDB puanı 1 ile 10 arasında olmalıdır.")
    private Double imdbScore;

    @Size(max = 500, message = "Poster URL en fazla 500 karakter olabilir.")
    private String posterUrl;

    @NotNull(message = "En az bir tür seçilmelidir.")
    private Set<String> genreIds;
}

