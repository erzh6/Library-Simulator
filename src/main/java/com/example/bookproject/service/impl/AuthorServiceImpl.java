package com.example.bookproject.service.impl;

import com.example.bookproject.dto.AuthorRequest;
import com.example.bookproject.dto.AuthorResponse;
import com.example.bookproject.dto.AuthorResponseDto;
import com.example.bookproject.exception.BusinessRuleException;
import com.example.bookproject.exception.NotFoundException;
import com.example.bookproject.mapper.AuthorMapper;
import com.example.bookproject.model.Author;
import com.example.bookproject.repo.AuthorRepository;
import com.example.bookproject.repo.BookRepository;
import com.example.bookproject.service.AuthorService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public List<AuthorResponse> getAll() {
//        List<Author> authors = authorRepository.findAll();
//        List<AuthorResponse> result = new ArrayList<>();
//        for (Author author : authors) {
//            result.add(AuthorMapper.toResponse(author));
//        }
//        return result;
        return authorRepository.getAuthors();
    }

    @Override
    public List<AuthorResponseDto> getAllAuthors() {
        return authorRepository.getAllAuthors();
    }

    @Override
    public AuthorResponse getById(Long id) {
        Author author = findAuthor(id);
        return AuthorMapper.toResponse(author);
    }

    @Override
    public AuthorResponse create(AuthorRequest request) {
        Author author = AuthorMapper.toAuthor(request);
        Author saved = authorRepository.save(author);
        return AuthorMapper.toResponse(saved);
    }

    @Override
    public AuthorResponse update(Long id, AuthorRequest request) {
        Author author = findAuthor(id);
        author.setFullName(request.getFullName());
        author.setBirthYear(request.getBirthYear());

        Author saved = authorRepository.save(author);
        return AuthorMapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        Author author = findAuthor(id);
        if (bookRepository.existsByAuthorId(id)) {
            throw new BusinessRuleException("Author has books, can't delete it");
        }
        authorRepository.delete(author);
    }

    private Author findAuthor(Long id) {
        Author author = authorRepository.findById(id).orElse(null);
        if (author == null) {
            throw new NotFoundException("Author", id);
        }
        return author;
    }
}
