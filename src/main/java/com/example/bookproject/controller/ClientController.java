package com.example.bookproject.controller;

import com.example.bookproject.service.BookService;
import com.example.bookproject.service.LoanService;
import com.example.bookproject.service.ReaderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Клиентская часть: каталог, взять книгу, мои книги, вернуть книгу
@Controller
public class ClientController {

    private final BookService bookService;
    private final ReaderService readerService;
    private final LoanService loanService;

    public ClientController(BookService bookService, ReaderService readerService, LoanService loanService) {
        this.bookService = bookService;
        this.readerService = readerService;
        this.loanService = loanService;
    }

    @GetMapping("/")
    public String showCatalog(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("books", bookService.search(q));
        model.addAttribute("readers", readerService.getAll());
        model.addAttribute("q", q);
        return "index";
    }

    @PostMapping("/borrow")
    public String borrow(@RequestParam Long bookId, @RequestParam Long readerId,
                         RedirectAttributes redirect) {
        try {
            loanService.borrow(bookId, readerId);
            redirect.addFlashAttribute("message", "Book was taken");
        } catch (RuntimeException e) {
            redirect.addFlashAttribute("error", e.getMessage());
            return "redirect:/";
        }
        return "redirect:/my?readerId=" + readerId;
    }

    @GetMapping("/my")
    public String showMyBooks(@RequestParam(required = false) Long readerId, Model model) {
        model.addAttribute("readers", readerService.getAll());
        if (readerId != null) {
            model.addAttribute("reader", readerService.getById(readerId));
            model.addAttribute("loans", loanService.getByReader(readerId));
        }
        return "my-books";
    }

    @PostMapping("/return/{loanId}")
    public String returnBook(@PathVariable Long loanId, @RequestParam Long readerId,
                             RedirectAttributes redirect) {
        try {
            loanService.returnBook(loanId);
            redirect.addFlashAttribute("message", "Book was returned");
        } catch (RuntimeException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/my?readerId=" + readerId;
    }
}
