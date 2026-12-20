package com.example.bookproject.repo;

import com.example.bookproject.dto.AuthorResponse;
import com.example.bookproject.dto.AuthorResponseDto;
import com.example.bookproject.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AuthorRepository extends JpaRepository <Author, Long> {

    @Query(value = "select id, full_name, birth_year from authors", nativeQuery = true)
    List<AuthorResponseDto> getAllAuthors();

    @Query("select new com.example.bookproject.dto.AuthorResponse(u.id, u.fullName, u.birthYear) from Author u")
    List<AuthorResponse> getAuthors();
}
