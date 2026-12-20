package com.example.bookproject.controller;

import com.example.bookproject.dto.GenreRequest;
import com.example.bookproject.service.GenreService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Админка: управление жанрами
@Controller
@RequestMapping("/admin/genres")
public class GenreWebController {

    private final GenreService genreService;

    public GenreWebController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping
    public String showGenreList(Model model) {
        model.addAttribute("genres", genreService.getAll());
        return "admin/genres";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("genre", new GenreRequest());
        return "admin/add-genre";
    }

    @PostMapping("/save")
    public String saveGenre(@Valid @ModelAttribute("genre") GenreRequest genre, BindingResult result,
                            Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "admin/add-genre";
        }
        try {
            genreService.create(genre);
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "admin/add-genre";
        }
        redirect.addFlashAttribute("message", "Genre added");
        return "redirect:/admin/genres";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        GenreRequest genre = new GenreRequest();
        genre.setName(genreService.getById(id).getName());
        model.addAttribute("genre", genre);
        model.addAttribute("genreId", id);
        return "admin/edit-genre";
    }

    @PostMapping("/update/{id}")
    public String updateGenre(@PathVariable Long id, @Valid @ModelAttribute("genre") GenreRequest genre,
                              BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            model.addAttribute("genreId", id);
            return "admin/edit-genre";
        }
        try {
            genreService.update(id, genre);
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("genreId", id);
            return "admin/edit-genre";
        }
        redirect.addFlashAttribute("message", "Genre updated");
        return "redirect:/admin/genres";
    }

    @GetMapping("/delete/{id}")
    public String deleteGenre(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            genreService.delete(id);
            redirect.addFlashAttribute("message", "Genre deleted");
        } catch (RuntimeException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/genres";
    }
}
