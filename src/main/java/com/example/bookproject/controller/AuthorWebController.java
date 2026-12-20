package com.example.bookproject.controller;

import com.example.bookproject.dto.AuthorRequest;
import com.example.bookproject.dto.AuthorResponse;
import com.example.bookproject.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Админка: управление авторами
@Controller
@RequestMapping("/admin/authors")
public class AuthorWebController {

    private final AuthorService authorService;

    public AuthorWebController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public String showAuthorList(Model model) {
        model.addAttribute("authors", authorService.getAll());
        return "admin/authors";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("author", new AuthorRequest());
        return "admin/add-author";
    }

    @PostMapping("/save")
    public String saveAuthor(@Valid @ModelAttribute("author") AuthorRequest author, BindingResult result,
                             RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "admin/add-author";
        }
        authorService.create(author);
        redirect.addFlashAttribute("message", "Author added");
        return "redirect:/admin/authors";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        AuthorResponse found = authorService.getById(id);
        AuthorRequest author = new AuthorRequest();
        author.setFullName(found.getFullName());
        author.setBirthYear(found.getBirthYear());
        model.addAttribute("author", author);
        model.addAttribute("authorId", id);
        return "admin/edit-author";
    }

    @PostMapping("/update/{id}")
    public String updateAuthor(@PathVariable Long id, @Valid @ModelAttribute("author") AuthorRequest author,
                               BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            model.addAttribute("authorId", id);
            return "admin/edit-author";
        }
        authorService.update(id, author);
        redirect.addFlashAttribute("message", "Author updated");
        return "redirect:/admin/authors";
    }

    @GetMapping("/delete/{id}")
    public String deleteAuthor(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            authorService.delete(id);
            redirect.addFlashAttribute("message", "Author deleted");
        } catch (RuntimeException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/authors";
    }
}
