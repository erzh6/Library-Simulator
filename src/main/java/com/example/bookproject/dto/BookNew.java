package com.example.bookproject.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class BookNew {

    @NotBlank(message = "Title is needed")
    @Size(max = 200, message = "Title max 200 characters")
    private String title;

    @NotBlank(message = "ISBN is needed")
    @Size(max = 17, message = "ISBN max 17 characters")
    private String isbn;

    private Integer publishYear;

    @Min(value = 1, message = "Total copies must be at least 1")
    private int totalCopies;

    @NotNull(message = "Author is needed")
    private Long authorId;

    private List<Long> genreIds = new ArrayList<>();
}
