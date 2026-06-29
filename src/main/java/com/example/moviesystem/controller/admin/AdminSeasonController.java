package com.example.moviesystem.controller.admin;

import com.example.moviesystem.dto.SeasonDto;
import com.example.moviesystem.service.ContentService;
import com.example.moviesystem.service.SeasonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/seasons")
@RequiredArgsConstructor
public class AdminSeasonController {

    private final SeasonService seasonService;
    private final ContentService contentService;

    @GetMapping("/content/{contentId}")
    public String listByContent(@PathVariable String contentId, Model model) {
        model.addAttribute("content", contentService.getById(contentId));
        model.addAttribute("seasons", seasonService.getByContent(contentId));
        return "admin/season/list";
    }

    @GetMapping("/create/{contentId}")
    public String createForm(@PathVariable String contentId, Model model) {
        SeasonDto dto = new SeasonDto();
        dto.setContentId(contentId);
        model.addAttribute("seasonDto", dto);
        model.addAttribute("content", contentService.getById(contentId));
        return "admin/season/form";
    }

    @PostMapping("/create/{contentId}")
    public String create(@PathVariable String contentId,
                         @Valid SeasonDto seasonDto,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("content", contentService.getById(contentId));
            return "admin/season/form";
        }
        seasonDto.setContentId(contentId);
        seasonService.create(seasonDto);
        return "redirect:/admin/seasons/content/" + contentId;
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable String id) {
        seasonService.delete(id);
        return "redirect:/admin";
    }
}

