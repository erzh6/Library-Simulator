package com.example.bookproject.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthorRequest {

    @NotBlank(message = "Full name is needed")
    @Size(max = 150, message = "Full name max 150 characters")
    private String fullName;

    private Integer birthYear;
}
