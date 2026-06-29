package com.example.moviesystem.controller.admin;

import com.example.moviesystem.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/reviews")
@RequiredArgsConstructor
public class AdminReviewController {

    private final ReviewRepository reviewRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("reviews", reviewRepository.findAll());
        return "admin/reviews/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable String id) {
        reviewRepository.deleteById(id);
        return "redirect:/admin/reviews";
    }
}

