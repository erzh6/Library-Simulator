package com.example.bookproject.controller;

import com.example.bookproject.dto.BookNew;
import com.example.bookproject.mapper.BookMapper;
import com.example.bookproject.service.AuthorService;
import com.example.bookproject.service.BookService;
import com.example.bookproject.service.GenreService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Админка: управление книгами
@Controller
@RequestMapping("/admin/books")
public class BookWebController {

    private final BookService bookService;
    private final AuthorService authorService;
    private final GenreService genreService;

    public BookWebController(BookService bookService, AuthorService authorService, GenreService genreService) {
        this.bookService = bookService;
        this.authorService = authorService;
        this.genreService = genreService;
    }

    @GetMapping
    public String showBookList(Model model) {
        model.addAttribute("books", bookService.getAll());
        return "admin/books";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("book", new BookNew());
        addAuthorsAndGenres(model);
        return "admin/add-book";
    }

    @PostMapping("/save")
    public String saveBook(@Valid @ModelAttribute("book") BookNew book, BindingResult result,
                           Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            addAuthorsAndGenres(model);
            return "admin/add-book";
        }
        try {
            bookService.create(book);
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            addAuthorsAndGenres(model);
            return "admin/add-book";
        }
        redirect.addFlashAttribute("message", "Book added");
        return "redirect:/admin/books";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("book", BookMapper.toForm(bookService.getById(id)));
        model.addAttribute("bookId", id);
        addAuthorsAndGenres(model);
        return "admin/edit-book";
    }

    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable Long id, @Valid @ModelAttribute("book") BookNew book,
                             BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            model.addAttribute("bookId", id);
            addAuthorsAndGenres(model);
            return "admin/edit-book";
        }
        try {
            bookService.update(id, book);
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("bookId", id);
            addAuthorsAndGenres(model);
            return "admin/edit-book";
        }
        redirect.addFlashAttribute("message", "Book updated");
        return "redirect:/admin/books";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            bookService.delete(id);
            redirect.addFlashAttribute("message", "Book deleted");
        } catch (RuntimeException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/books";
    }

    // списки для выпадающего списка авторов и чекбоксов жанров в форме
    private void addAuthorsAndGenres(Model model) {
        model.addAttribute("authors", authorService.getAll());
        model.addAttribute("genres", genreService.getAll());
    }
}
