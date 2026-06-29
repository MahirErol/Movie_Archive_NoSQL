package com.example.moviesystem.dto;

import com.example.moviesystem.enums.WatchStatus;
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
public class WatchlistDto {

    private String id;

    @NotBlank(message = "İçerik bilgisi zorunludur.")
    private String contentId;
    
    private String contentTitle;

    @NotNull(message = "İzleme durumu seçilmelidir.")
    private WatchStatus status;
    
    private LocalDateTime createdAt;
}

