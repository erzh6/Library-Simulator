package com.example.bookproject.service.impl;

import com.example.bookproject.dto.ReaderResponse;
import com.example.bookproject.exception.NotFoundException;
import com.example.bookproject.mapper.ReaderMapper;
import com.example.bookproject.model.Reader;
import com.example.bookproject.repo.ReaderRepository;
import com.example.bookproject.service.ReaderService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReaderServiceImpl implements ReaderService {

    private final ReaderRepository readerRepository;

    public ReaderServiceImpl(ReaderRepository readerRepository) {
        this.readerRepository = readerRepository;
    }

    @Override
    public List<ReaderResponse> getAll() {
        List<ReaderResponse> result = new ArrayList<>();
        for (Reader reader : readerRepository.findAll()) {
            result.add(ReaderMapper.toResponse(reader));
        }
        return result;
    }

    @Override
    public ReaderResponse getById(Long id) {
        Reader reader = readerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Reader", id));
        return ReaderMapper.toResponse(reader);
    }
}
