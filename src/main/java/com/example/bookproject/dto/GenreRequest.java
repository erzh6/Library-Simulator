package com.example.bookproject.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GenreRequest {
    @NotBlank(message = "Name is needed")
    @Size(max = 50)
    private String name;
}
