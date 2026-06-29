package com.example.moviesystem.controller;

import com.example.moviesystem.dto.ContentDto;
import com.example.moviesystem.dto.ReviewDto;
import com.example.moviesystem.enums.ContentType;
import com.example.moviesystem.security.CustomUserDetails;
import com.example.moviesystem.service.ContentService;
import com.example.moviesystem.service.FavoriteService;
import com.example.moviesystem.service.ReviewService;
import com.example.moviesystem.service.WatchlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class ContentController {

    private final ContentService contentService;
    private final ReviewService reviewService;
    private final FavoriteService favoriteService;
    private final WatchlistService watchlistService;

    @GetMapping("/contents")
    public String listContents(@RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "12") int size,
                               @RequestParam(required = false) String query,
                               Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ContentDto> contentPage;

        if (query != null && !query.isBlank()) {
            contentPage = contentService.searchByTitle(query, pageable);
        } else {
            contentPage = contentService.getAll(pageable);
        }

        model.addAttribute("contents", contentPage.getContent());
        model.addAttribute("page", contentPage);
        model.addAttribute("query", query);
        return "contents/list";
    }

    @GetMapping("/contents/{id}")
    public String contentDetail(@PathVariable String id,
                                @AuthenticationPrincipal CustomUserDetails currentUser,
                                Model model) {
        ContentDto content = contentService.getById(id);
        model.addAttribute("content", content);
        model.addAttribute("reviews", reviewService.getByContent(id));
        model.addAttribute("averageRating", reviewService.getAverageRating(id));
        
        ReviewDto reviewDto = new ReviewDto();
        reviewDto.setContentId(id);
        model.addAttribute("reviewDto", reviewDto);

        if (currentUser != null) {
            String userId = currentUser.getId();
            model.addAttribute("hasReviewed", reviewService.hasUserReviewedContent(userId, id));
            model.addAttribute("isFavorite", favoriteService.isFavorite(userId, id));
            model.addAttribute("inWatchlist", watchlistService.isInWatchlist(userId, id));
        }

        return "contents/detail";
    }

    @GetMapping("/movies")
    public String listMovies(@RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "12") int size,
                             Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ContentDto> contentPage = contentService.getByType(ContentType.MOVIE, pageable);
        model.addAttribute("contents", contentPage.getContent());
        model.addAttribute("page", contentPage);
        model.addAttribute("type", "MOVIE");
        return "contents/list";
    }

    @GetMapping("/series")
    public String listSeries(@RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "12") int size,
                             Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ContentDto> contentPage = contentService.getByType(ContentType.SERIES, pageable);
        model.addAttribute("contents", contentPage.getContent());
        model.addAttribute("page", contentPage);
        model.addAttribute("type", "SERIES");
        return "contents/list";
    }
}

