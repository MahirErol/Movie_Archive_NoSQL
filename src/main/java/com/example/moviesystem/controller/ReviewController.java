package com.example.moviesystem.controller;

import com.example.moviesystem.dto.ReviewDto;
import com.example.moviesystem.security.CustomUserDetails;
import com.example.moviesystem.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping("/reviews/add")
    public String addReview(@AuthenticationPrincipal CustomUserDetails currentUser,
                            @Valid @ModelAttribute("reviewDto") ReviewDto reviewDto,
                            BindingResult bindingResult,
                            Model model) {
        if (currentUser == null) {
            return "redirect:/login";
        }

        String userId = currentUser.getId();

        if (bindingResult.hasErrors()) {
            model.addAttribute("validationErrors", bindingResult.getAllErrors());
            return "redirect:/contents/" + reviewDto.getContentId() + "?error";
        }

        reviewService.create(userId, reviewDto);
        return "redirect:/contents/" + reviewDto.getContentId();
    }

    @PostMapping("/reviews/update/{id}")
    public String updateReview(@PathVariable String id,
                               @AuthenticationPrincipal CustomUserDetails currentUser,
                               @Valid @ModelAttribute("reviewDto") ReviewDto reviewDto,
                               BindingResult bindingResult) {
        if (currentUser == null) {
            return "redirect:/login";
        }

        String userId = currentUser.getId();

        if (bindingResult.hasErrors()) {
            return "redirect:/contents/" + reviewDto.getContentId() + "?error";
        }

        reviewService.update(userId, id, reviewDto);
        return "redirect:/contents/" + reviewDto.getContentId();
    }

    @PostMapping("/reviews/delete/{id}")
    public String deleteReview(@PathVariable String id,
                               @AuthenticationPrincipal CustomUserDetails currentUser,
                               @RequestParam(required = false) String contentId) {
        if (currentUser == null) {
            return "redirect:/login";
        }

        String userId = currentUser.getId();
        reviewService.delete(userId, id);

        if (contentId != null) {
            return "redirect:/contents/" + contentId;
        }
        return "redirect:/contents";
    }
}

