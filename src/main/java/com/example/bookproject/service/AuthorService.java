package com.example.bookproject.service;

import com.example.bookproject.dto.AuthorRequest;
import com.example.bookproject.dto.AuthorResponse;
import com.example.bookproject.dto.AuthorResponseDto;

import java.util.List;

public interface AuthorService {

    List<AuthorResponse> getAll();
    List<AuthorResponseDto> getAllAuthors();

    AuthorResponse getById(Long id);

    AuthorResponse create(AuthorRequest request);

    AuthorResponse update(Long id, AuthorRequest request);

    void delete(Long id);
}
