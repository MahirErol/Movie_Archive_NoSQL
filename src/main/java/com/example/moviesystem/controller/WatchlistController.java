package com.example.moviesystem.controller;

import com.example.moviesystem.dto.WatchlistDto;
import com.example.moviesystem.enums.WatchStatus;
import com.example.moviesystem.security.CustomUserDetails;
import com.example.moviesystem.service.WatchlistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class WatchlistController {

    private final WatchlistService watchlistService;

    @GetMapping("/watchlist")
    public String watchlist(@AuthenticationPrincipal CustomUserDetails currentUser,
                            @RequestParam(required = false) WatchStatus status,
                            Model model) {
        if (currentUser == null) {
            return "redirect:/login";
        }

        List<WatchlistDto> items = watchlistService.getUserWatchlist(currentUser.getId());
        model.addAttribute("watchlist", items);
        model.addAttribute("statusFilter", status);
        return "watchlist/list";
    }

    @PostMapping("/watchlist/add/{contentId}")
    public String addToWatchlist(@PathVariable String contentId,
                                 @AuthenticationPrincipal CustomUserDetails currentUser,
                                 @RequestParam(defaultValue = "PLAN_TO_WATCH") WatchStatus status) {
        if (currentUser == null) {
            return "redirect:/login";
        }

        WatchlistDto dto = WatchlistDto.builder()
                .contentId(contentId)
                .status(status)
                .build();
        watchlistService.addToWatchlist(currentUser.getId(), dto);
        return "redirect:/contents/" + contentId;
    }

    @PostMapping("/watchlist/update/{id}")
    public String updateWatchlist(@PathVariable String id,
                                  @AuthenticationPrincipal CustomUserDetails currentUser,
                                  @Valid WatchlistDto dto,
                                  BindingResult bindingResult) {
        if (currentUser == null) {
            return "redirect:/login";
        }

        if (bindingResult.hasErrors()) {
            return "redirect:/watchlist?error";
        }

        watchlistService.updateStatus(currentUser.getId(), id, dto);
        return "redirect:/watchlist";
    }

    @PostMapping("/watchlist/remove/{id}")
    public String removeWatchlist(@PathVariable String id,
                                  @AuthenticationPrincipal CustomUserDetails currentUser) {
        if (currentUser == null) {
            return "redirect:/login";
        }

        watchlistService.removeFromWatchlist(currentUser.getId(), id);
        return "redirect:/watchlist";
    }
}

