package com.example.bookproject.service.impl;

import com.example.bookproject.dto.GenreRequest;
import com.example.bookproject.dto.GenreResponse;
import com.example.bookproject.exception.BusinessRuleException;
import com.example.bookproject.exception.NotFoundException;
import com.example.bookproject.mapper.GenreMapper;
import com.example.bookproject.model.Genre;
import com.example.bookproject.repo.GenreRepository;
import com.example.bookproject.repo.BookRepository;
import com.example.bookproject.service.GenreService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;
    private final BookRepository bookRepository;

    public GenreServiceImpl(GenreRepository genreRepository, BookRepository bookRepository) {
        this.genreRepository = genreRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public List<GenreResponse> getAll() {
        List<Genre> genres = genreRepository.findAll();
        List<GenreResponse> result = new ArrayList<>();
        for (Genre genre : genres) {
            result.add(GenreMapper.toResponse(genre));
        }
        return result;
    }

    @Override
    public GenreResponse getById(Long id) {
        Genre genre = findGenre(id);
        return GenreMapper.toResponse(genre);
    }

    @Override
    public GenreResponse create(GenreRequest request) {
        if (genreRepository.existsByName(request.getName())) {
            throw new BusinessRuleException("Genre " + request.getName() + " already exists");
        }

        Genre genre = GenreMapper.toGenre(request);
        Genre saved = genreRepository.save(genre);
        return GenreMapper.toResponse(saved);
    }

    @Override
    public GenreResponse update(Long id, GenreRequest request) {
        Genre genre = findGenre(id);
        boolean nameChanged = !genre.getName().equals(request.getName());
        if (nameChanged && genreRepository.existsByName(request.getName())) {
            throw new BusinessRuleException("Genre " + request.getName() + " already exists");
        }

        genre.setName(request.getName());

        Genre saved = genreRepository.save(genre);
        return GenreMapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        Genre genre = findGenre(id);
        if (bookRepository.existsByGenresId(id)) {
            throw new BusinessRuleException("Genre has books, can't delete it");
        }
        genreRepository.delete(genre);
    }

    private Genre findGenre(Long id) {
        Genre genre = genreRepository.findById(id).orElse(null);
        if (genre == null) {
            throw new NotFoundException("Genre", id);
        }
        return genre;
    }
}
