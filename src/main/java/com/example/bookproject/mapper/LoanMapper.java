package com.example.bookproject.mapper;

import com.example.bookproject.dto.LoanResponse;
import com.example.bookproject.model.Loan;

public class LoanMapper {

    public static LoanResponse toResponse(Loan loan) {
        LoanResponse response = new LoanResponse();
        response.setId(loan.getId());
        response.setBookId(loan.getBook().getId());
        response.setBookTitle(loan.getBook().getTitle());
        response.setReaderId(loan.getReader().getId());
        response.setReaderName(loan.getReader().getFullName());
        response.setLoanDate(loan.getLoanDate());
        response.setReturnDate(loan.getReturnDate());
        response.setActive(loan.isActive());
        return response;
    }
}
