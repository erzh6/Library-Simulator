package com.example.bookproject.service;

import com.example.bookproject.dto.LoanResponse;

import java.util.List;

public interface LoanService {

    List<LoanResponse> getAll();

    List<LoanResponse> getByReader(Long readerId);

    LoanResponse borrow(Long bookId, Long readerId);

    LoanResponse returnBook(Long loanId);
}
