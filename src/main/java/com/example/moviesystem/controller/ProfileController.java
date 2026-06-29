package com.example.moviesystem.controller;

import com.example.moviesystem.entity.User;
import com.example.moviesystem.security.CustomUserDetails;
import com.example.moviesystem.service.FavoriteService;
import com.example.moviesystem.service.ReviewService;
import com.example.moviesystem.service.UserService;
import com.example.moviesystem.service.WatchlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class ProfileController {

    private final UserService userService;
    private final FavoriteService favoriteService;
    private final WatchlistService watchlistService;
    private final ReviewService reviewService;

    @GetMapping("/profile")
    public String profile(@AuthenticationPrincipal CustomUserDetails currentUser,
                          Model model) {
        if (currentUser == null) {
            return "redirect:/login";
        }

        User user = userService.getProfile(currentUser.getId());
        model.addAttribute("user", user);
        model.addAttribute("favoriteCount", favoriteService.getUserFavorites(user.getId()).size());
        model.addAttribute("watchlistCount", watchlistService.getUserWatchlist(user.getId()).size());
        // Yorum sayısı için basit çözüm: tüm içerikler üzerinden değil, ileride optimize edilebilir.
        model.addAttribute("hasReviews", true);

        return "profile";
    }
}

