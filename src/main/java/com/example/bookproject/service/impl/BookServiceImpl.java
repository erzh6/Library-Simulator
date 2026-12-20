package com.example.bookproject.service.impl;

import com.example.bookproject.dto.BookNew;
import com.example.bookproject.dto.BookResponse;
import com.example.bookproject.exception.BusinessRuleException;
import com.example.bookproject.exception.NotFoundException;
import com.example.bookproject.mapper.BookMapper;
import com.example.bookproject.model.Author;
import com.example.bookproject.model.Book;
import com.example.bookproject.model.Genre;
import com.example.bookproject.repo.AuthorRepository;
import com.example.bookproject.repo.BookRepository;
import com.example.bookproject.repo.GenreRepository;
import com.example.bookproject.repo.LoanRepository;
import com.example.bookproject.service.BookService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final GenreRepository genreRepository;
    private final LoanRepository loanRepository;

    public BookServiceImpl(BookRepository bookRepository, AuthorRepository authorRepository,
                           GenreRepository genreRepository, LoanRepository loanRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.genreRepository = genreRepository;
        this.loanRepository = loanRepository;
    }

    @Override
    public List<BookResponse> getAll() {
        List<Book> books = bookRepository.findAll();
        return toResponseList(books);
    }

    @Override
    public List<BookResponse> search(String title) {
        if (title == null || title.isBlank()) {
            return getAll();
        }
        return toResponseList(bookRepository.findByTitleContainingIgnoreCase(title.trim()));
    }

    @Override
    public BookResponse getById(Long id) {
        Book book = findBook(id);
        return BookMapper.toResponse(book);
    }

    @Override
    @Transactional
    public BookResponse create(BookNew request) {
        if (bookRepository.existsByIsbn(request.getIsbn())) {
            throw new BusinessRuleException("Book with ISBN " + request.getIsbn() + " already exists");
        }

        Book book = BookMapper.toBook(request);
        book.setAuthor(findAuthor(request.getAuthorId()));
        book.setGenres(findGenres(request.getGenreIds()));
        Book saved = bookRepository.save(book);
        return BookMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public BookResponse update(Long id, BookNew request) {
        Book book = findBook(id);

        boolean isbnChanged = !book.getIsbn().equals(request.getIsbn());
        if (isbnChanged && bookRepository.existsByIsbn(request.getIsbn())) {
            throw new BusinessRuleException("Book with ISBN " + request.getIsbn() + " already exists");
        }

        // нельзя сделать экземпляров меньше чем сейчас на руках
        int issued = book.getIssuedCopies();
        if (request.getTotalCopies() < issued) {
            throw new BusinessRuleException("Total copies can't be less than issued copies (" + issued + ")");
        }

        book.setTitle(request.getTitle());
        book.setIsbn(request.getIsbn());
        book.setPublishYear(request.getPublishYear());
        book.setTotalCopies(request.getTotalCopies());
        book.setAvailableCopies(request.getTotalCopies() - issued);
        book.setAuthor(findAuthor(request.getAuthorId()));
        book.setGenres(findGenres(request.getGenreIds()));
        Book saved = bookRepository.save(book);
        return BookMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Book book = findBook(id);
        if (loanRepository.existsByBookId(id)) {
            throw new BusinessRuleException("Book has loans history, can't delete it");
        }
        bookRepository.delete(book);
    }

    private Book findBook(Long id) {
        Book book = bookRepository.findById(id).orElse(null);
        if (book == null) {
            throw new NotFoundException("Book", id);
        }
        return book;
    }

    private Author findAuthor(Long authorId) {
        return authorRepository.findById(authorId)
                .orElseThrow(() -> new NotFoundException("Author", authorId));
    }

    private Set<Genre> findGenres(List<Long> genreIds) {
        Set<Genre> genres = new HashSet<>();
        if (genreIds == null) {
            return genres;
        }
        for (Long genreId : genreIds) {
            Genre genre = genreRepository.findById(genreId)
                    .orElseThrow(() -> new NotFoundException("Genre", genreId));
            genres.add(genre);
        }
        return genres;
    }

    private List<BookResponse> toResponseList(List<Book> books) {
        List<BookResponse> result = new ArrayList<>();
        for (Book book : books) {
            result.add(BookMapper.toResponse(book));
        }
        return result;
    }
}
