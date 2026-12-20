package com.example.bookproject.service;

import com.example.bookproject.dto.ReaderResponse;

import java.util.List;

public interface ReaderService {

    List<ReaderResponse> getAll();

    ReaderResponse getById(Long id);
}
