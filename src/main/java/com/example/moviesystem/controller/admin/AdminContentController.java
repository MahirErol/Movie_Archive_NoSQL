package com.example.moviesystem.controller.admin;

import com.example.moviesystem.dto.ContentDto;
import com.example.moviesystem.dto.GenreDto;
import com.example.moviesystem.service.ContentService;
import com.example.moviesystem.service.GenreService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin/contents")
@RequiredArgsConstructor
public class AdminContentController {

    private final ContentService contentService;
    private final GenreService genreService;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "20") int size,
                       Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ContentDto> contentPage = contentService.getAll(pageable);
        model.addAttribute("page", contentPage);
        model.addAttribute("contents", contentPage.getContent());
        return "admin/contents/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("contentDto", new ContentDto());
        model.addAttribute("genres", genreService.getAll());
        model.addAttribute("formAction", "/admin/contents/create");
        return "admin/contents/form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("contentDto") ContentDto contentDto,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("genres", genreService.getAll());
            model.addAttribute("formAction", "/admin/contents/create");
            return "admin/contents/form";
        }
        contentService.create(contentDto);
        return "redirect:/admin/contents";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable String id, Model model) {
        ContentDto dto = contentService.getById(id);
        model.addAttribute("contentDto", dto);
        model.addAttribute("genres", genreService.getAll());
        model.addAttribute("formAction", "/admin/contents/edit/" + id);
        return "admin/contents/form";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable String id,
                       @Valid @ModelAttribute("contentDto") ContentDto contentDto,
                       BindingResult bindingResult,
                       Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("genres", genreService.getAll());
            model.addAttribute("formAction", "/admin/contents/edit/" + id);
            return "admin/contents/form";
        }
        contentService.update(id, contentDto);
        return "redirect:/admin/contents";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable String id) {
        contentService.delete(id);
        return "redirect:/admin/contents";
    }
}

