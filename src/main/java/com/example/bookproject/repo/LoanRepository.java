package com.example.bookproject.repo;

import com.example.bookproject.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> findByReaderIdOrderByLoanDateDesc(Long readerId);

    List<Loan> findAllByOrderByLoanDateDesc();

    int countByReaderIdAndReturnDateIsNull(Long readerId);

    boolean existsByBookIdAndReaderIdAndReturnDateIsNull(Long bookId, Long readerId);

    boolean existsByBookId(Long bookId);
}
