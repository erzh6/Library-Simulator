package com.example.bookproject.controller;

import com.example.bookproject.service.LoanService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

// Админка: все выдачи книг
@Controller
@RequestMapping("/admin/loans")
public class LoanWebController {

    private final LoanService loanService;

    public LoanWebController(LoanService loanService) {
        this.loanService = loanService;
    }

    @GetMapping
    public String showLoanList(Model model) {
        model.addAttribute("loans", loanService.getAll());
        return "admin/loans";
    }
}
