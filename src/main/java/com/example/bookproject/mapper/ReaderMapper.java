package com.example.bookproject.mapper;

import com.example.bookproject.dto.ReaderResponse;
import com.example.bookproject.model.Reader;

public class ReaderMapper {

    public static ReaderResponse toResponse(Reader reader) {
        ReaderResponse response = new ReaderResponse();
        response.setId(reader.getId());
        response.setFullName(reader.getFullName());
        response.setEmail(reader.getEmail());
        return response;
    }
}
