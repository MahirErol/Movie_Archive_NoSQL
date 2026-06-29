package com.example.moviesystem.controller.admin;

import com.example.moviesystem.repository.ContentRepository;
import com.example.moviesystem.repository.ReviewRepository;
import com.example.moviesystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
@Slf4j
public class AdminController {

    private final UserRepository userRepository;
    private final ContentRepository contentRepository;
    private final ReviewRepository reviewRepository;

    @GetMapping
    public String dashboard(Model model) {
        log.info("Admin dashboard requested");
        
        long totalUsers = userRepository.count();
        long totalContents = contentRepository.count();
        long totalReviews = reviewRepository.count();
        long totalMovies = contentRepository.findAll().stream()
                .filter(c -> c.getType() != null && c.getType().name().equals("MOVIE"))
                .count();
        long totalSeries = contentRepository.findAll().stream()
                .filter(c -> c.getType() != null && c.getType().name().equals("SERIES"))
                .count();

        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("totalContents", totalContents);
        model.addAttribute("totalReviews", totalReviews);
        model.addAttribute("totalMovies", totalMovies);
        model.addAttribute("totalSeries", totalSeries);

        log.info("Returning admin/dashboard template");
        return "admin/dashboard";
    }
}

