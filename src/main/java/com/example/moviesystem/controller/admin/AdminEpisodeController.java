package com.example.moviesystem.controller.admin;

import com.example.moviesystem.dto.EpisodeDto;
import com.example.moviesystem.service.EpisodeService;
import com.example.moviesystem.service.SeasonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/episodes")
@RequiredArgsConstructor
public class AdminEpisodeController {

    private final EpisodeService episodeService;
    private final SeasonService seasonService;

    @GetMapping("/season/{seasonId}")
    public String listBySeason(@PathVariable String seasonId, Model model) {
        model.addAttribute("seasonId", seasonId);
        model.addAttribute("episodes", episodeService.getBySeason(seasonId));
        return "admin/episodes/list";
    }

    @GetMapping("/create/{seasonId}")
    public String createForm(@PathVariable String seasonId, Model model) {
        EpisodeDto dto = new EpisodeDto();
        dto.setSeasonId(seasonId);
        model.addAttribute("episodeDto", dto);
        model.addAttribute("season", seasonService.getById(seasonId));
        return "admin/episodes/form";
    }

    @PostMapping("/create/{seasonId}")
    public String create(@PathVariable String seasonId,
                         @Valid @ModelAttribute("episodeDto") EpisodeDto episodeDto,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("season", seasonService.getById(seasonId));
            return "admin/episodes/form";
        }
        episodeDto.setSeasonId(seasonId);
        episodeService.create(episodeDto);
        return "redirect:/admin/episodes/season/" + seasonId;
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable String id, Model model) {
        EpisodeDto dto = episodeService.getById(id);
        model.addAttribute("episodeDto", dto);
        model.addAttribute("season", seasonService.getById(dto.getSeasonId()));
        return "admin/episodes/form";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable String id,
                       @Valid @ModelAttribute("episodeDto") EpisodeDto episodeDto,
                       BindingResult bindingResult,
                       Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("season", seasonService.getById(episodeDto.getSeasonId()));
            return "admin/episodes/form";
        }
        episodeService.update(id, episodeDto);
        return "redirect:/admin/episodes/season/" + episodeDto.getSeasonId();
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable String id) {
        episodeService.delete(id);
        return "redirect:/admin";
    }
}

