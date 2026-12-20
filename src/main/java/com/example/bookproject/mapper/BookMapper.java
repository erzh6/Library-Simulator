package com.example.bookproject.mapper;

import com.example.bookproject.dto.BookNew;
import com.example.bookproject.dto.BookResponse;
import com.example.bookproject.model.Book;
import com.example.bookproject.model.Genre;

import java.util.ArrayList;
import java.util.List;

public class BookMapper {

    public static Book toBook(BookNew request) {
        return new Book(
                request.getTitle(),
                request.getIsbn(),
                request.getPublishYear(),
                request.getTotalCopies()
        );
    }

    public static BookResponse toResponse(Book book) {
        BookResponse response = new BookResponse();
        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setIsbn(book.getIsbn());
        response.setPublishYear(book.getPublishYear());
        response.setTotalCopies(book.getTotalCopies());
        response.setAvailableCopies(book.getAvailableCopies());
        if (book.getAuthor() != null) {
            response.setAuthorId(book.getAuthor().getId());
            response.setAuthorName(book.getAuthor().getFullName());
        }
        List<Long> genreIds = new ArrayList<>();
        List<String> genres = new ArrayList<>();
        for (Genre genre : book.getGenres()) {
            genreIds.add(genre.getId());
            genres.add(genre.getName());
        }
        response.setGenreIds(genreIds);
        response.setGenres(genres);
        return response;
    }

    // для формы редактирования в админке
    public static BookNew toForm(BookResponse book) {
        BookNew form = new BookNew();
        form.setTitle(book.getTitle());
        form.setIsbn(book.getIsbn());
        form.setPublishYear(book.getPublishYear());
        form.setTotalCopies(book.getTotalCopies());
        form.setAuthorId(book.getAuthorId());
        form.setGenreIds(book.getGenreIds());
        return form;
    }
}
