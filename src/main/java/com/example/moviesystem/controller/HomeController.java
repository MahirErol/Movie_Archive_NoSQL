package com.example.moviesystem.controller;

import com.example.moviesystem.dto.ContentDto;
import com.example.moviesystem.service.ContentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final ContentService contentService;

    @GetMapping("/")
    public String home(Model model) {
        List<ContentDto> latest = contentService.getLatestContents(8);
        List<ContentDto> topRated = contentService.getTopRatedContents(8);
        model.addAttribute("latestContents", latest);
        model.addAttribute("topRatedContents", topRated);
        return "index";
    }
}

