package com.example.bookproject.service.impl;

import com.example.bookproject.dto.LoanResponse;
import com.example.bookproject.exception.BusinessRuleException;
import com.example.bookproject.exception.NotFoundException;
import com.example.bookproject.mapper.LoanMapper;
import com.example.bookproject.model.Book;
import com.example.bookproject.model.Loan;
import com.example.bookproject.model.Reader;
import com.example.bookproject.repo.BookRepository;
import com.example.bookproject.repo.LoanRepository;
import com.example.bookproject.repo.ReaderRepository;
import com.example.bookproject.service.LoanService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class LoanServiceImpl implements LoanService {

    private static final int MAX_ACTIVE_LOANS = 3;

    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;
    private final ReaderRepository readerRepository;

    public LoanServiceImpl(LoanRepository loanRepository, BookRepository bookRepository,
                           ReaderRepository readerRepository) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
        this.readerRepository = readerRepository;
    }

    @Override
    public List<LoanResponse> getAll() {
        return toResponseList(loanRepository.findAllByOrderByLoanDateDesc());
    }

    @Override
    public List<LoanResponse> getByReader(Long readerId) {
        return toResponseList(loanRepository.findByReaderIdOrderByLoanDateDesc(readerId));
    }

    @Override
    @Transactional
    public LoanResponse borrow(Long bookId, Long readerId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new NotFoundException("Book", bookId));
        Reader reader = readerRepository.findById(readerId)
                .orElseThrow(() -> new NotFoundException("Reader", readerId));

        if (loanRepository.countByReaderIdAndReturnDateIsNull(readerId) >= MAX_ACTIVE_LOANS) {
            throw new BusinessRuleException("Reader can't have more than " + MAX_ACTIVE_LOANS + " books at once");
        }
        if (loanRepository.existsByBookIdAndReaderIdAndReturnDateIsNull(bookId, readerId)) {
            throw new BusinessRuleException("Reader already has this book");
        }

        book.takeCopy(); // тут проверка что есть свободные экземпляры
        Loan loan = new Loan(book, reader);
        return LoanMapper.toResponse(loanRepository.save(loan));
    }

    @Override
    @Transactional
    public LoanResponse returnBook(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new NotFoundException("Loan", loanId));
        if (!loan.isActive()) {
            throw new BusinessRuleException("Book is already returned");
        }
        loan.setReturnDate(LocalDate.now());
        loan.getBook().returnCopy();
        return LoanMapper.toResponse(loanRepository.save(loan));
    }

    private List<LoanResponse> toResponseList(List<Loan> loans) {
        List<LoanResponse> result = new ArrayList<>();
        for (Loan loan : loans) {
            result.add(LoanMapper.toResponse(loan));
        }
        return result;
    }
}
