package com.example.moviesystem.controller;

import com.example.moviesystem.entity.Favorite;
import com.example.moviesystem.security.CustomUserDetails;
import com.example.moviesystem.service.FavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    @PostMapping("/favorites/add/{contentId}")
    public String addFavorite(@PathVariable String contentId,
                              @AuthenticationPrincipal CustomUserDetails currentUser) {
        if (currentUser == null) {
            return "redirect:/login";
        }

        favoriteService.addFavorite(currentUser.getId(), contentId);
        return "redirect:/contents/" + contentId;
    }

    @PostMapping("/favorites/remove/{contentId}")
    public String removeFavorite(@PathVariable String contentId,
                                 @AuthenticationPrincipal CustomUserDetails currentUser) {
        if (currentUser == null) {
            return "redirect:/login";
        }

        favoriteService.removeFavorite(currentUser.getId(), contentId);
        return "redirect:/contents/" + contentId;
    }

    @GetMapping("/favorites")
    public String favorites(@AuthenticationPrincipal CustomUserDetails currentUser,
                            Model model) {
        if (currentUser == null) {
            return "redirect:/login";
        }

        List<Favorite> favorites = favoriteService.getUserFavorites(currentUser.getId());
        model.addAttribute("favorites", favorites);
        return "favorites/list";
    }
}

