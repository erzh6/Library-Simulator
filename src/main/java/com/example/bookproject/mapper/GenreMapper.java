package com.example.bookproject.mapper;

import com.example.bookproject.dto.GenreRequest;
import com.example.bookproject.dto.GenreResponse;
import com.example.bookproject.model.Genre;

public class GenreMapper {

    public static Genre toGenre(GenreRequest request){
        return new Genre(request.getName());
    }
    public static GenreResponse toResponse(Genre genre){
        GenreResponse response = new GenreResponse();
        response.setId(genre.getId());
        response.setName(genre.getName());
        return response;
    }
}
