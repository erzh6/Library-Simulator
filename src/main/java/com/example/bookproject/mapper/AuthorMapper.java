package com.example.bookproject.mapper;

import com.example.bookproject.dto.AuthorRequest;
import com.example.bookproject.dto.AuthorResponse;
import com.example.bookproject.model.Author;

public class AuthorMapper {

    public static Author toAuthor(AuthorRequest request) {
        return new Author(request.getFullName(), request.getBirthYear());
    }

    public static AuthorResponse toResponse(Author author) {
        AuthorResponse response = new AuthorResponse();
        response.setId(author.getId());
        response.setFullName(author.getFullName());
        response.setBirthYear(author.getBirthYear());
        return response;
    }
}
