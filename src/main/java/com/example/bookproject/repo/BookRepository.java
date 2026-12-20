package com.example.bookproject.repo;

import com.example.bookproject.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    boolean existsByIsbn(String isbn);

    List<Book> findByTitleContainingIgnoreCase(String title);

    boolean existsByAuthorId(Long authorId);

    boolean existsByGenresId(Long genreId);
}
