package com.example.moviesystem.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewDto {

    private String id;

    @NotBlank(message = "İçerik bilgisi zorunludur.")
    private String contentId;

    private String userId;
    
    private String username;

    @NotNull(message = "Puan alanı zorunludur.")
    @Min(value = 1, message = "Puan 1 ile 10 arasında olmalıdır.")
    @Max(value = 10, message = "Puan 1 ile 10 arasında olmalıdır.")
    private Integer rating;

    @NotBlank(message = "Yorum metni boş olamaz.")
    private String comment;
    
    private LocalDateTime createdAt;
}

