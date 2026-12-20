package com.example.bookproject.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BookResponse {
    private Long id;
    private String title;
    private String isbn;
    private Integer publishYear;
    private int totalCopies;
    private int availableCopies;
    private Long authorId;
    private String authorName;
    private List<Long> genreIds;
    private List<String> genres;
}
