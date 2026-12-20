package com.example.bookproject.service;

import com.example.bookproject.dto.GenreRequest;
import com.example.bookproject.dto.GenreResponse;

import java.util.List;

public interface GenreService {

    List<GenreResponse> getAll();

    GenreResponse getById(Long id);

    GenreResponse create(GenreRequest request);

    GenreResponse update(Long id, GenreRequest request);

    void delete(Long id);
}
