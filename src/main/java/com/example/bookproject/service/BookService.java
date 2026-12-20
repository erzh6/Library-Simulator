package com.example.bookproject.service;

import com.example.bookproject.dto.BookNew;
import com.example.bookproject.dto.BookResponse;

import java.util.List;

public interface BookService {

    List<BookResponse> getAll();

    List<BookResponse> search(String title);

    BookResponse getById(Long id);

    BookResponse create(BookNew request);

    BookResponse update(Long id, BookNew request);

    void delete(Long id);
}
