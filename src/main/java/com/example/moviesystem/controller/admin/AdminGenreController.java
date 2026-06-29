package com.example.moviesystem.controller.admin;

import com.example.moviesystem.dto.GenreDto;
import com.example.moviesystem.service.GenreService;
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

import java.util.List;

@Controller
@RequestMapping("/admin/genres")
@RequiredArgsConstructor
public class AdminGenreController {

    private final GenreService genreService;

    @GetMapping
    public String list(Model model) {
        List<GenreDto> genres = genreService.getAll();
        model.addAttribute("genres", genres);
        return "admin/genres/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("genreDto", new GenreDto());
        return "admin/genres/form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("genreDto") GenreDto genreDto,
                         BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "admin/genres/form";
        }
        genreService.create(genreDto);
        return "redirect:/admin/genres";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable String id, Model model) {
        GenreDto dto = genreService.getById(id);
        model.addAttribute("genreDto", dto);
        return "admin/genres/form";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable String id,
                       @Valid @ModelAttribute("genreDto") GenreDto genreDto,
                       BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "admin/genres/form";
        }
        genreService.update(id, genreDto);
        return "redirect:/admin/genres";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable String id) {
        genreService.delete(id);
        return "redirect:/admin/genres";
    }
}

