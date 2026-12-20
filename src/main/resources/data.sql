INSERT INTO authors (full_name, birth_year) VALUES ('Chingiz Aitmatov', 1928);
INSERT INTO authors (full_name, birth_year) VALUES ('Fyodor Dostoevsky', 1821);
INSERT INTO authors (full_name, birth_year) VALUES ('George Orwell', 1903);
INSERT INTO authors (full_name, birth_year) VALUES ('J. K. Rowling', 1965);

INSERT INTO genres (name) VALUES ('Novel');
INSERT INTO genres (name) VALUES ('Classic');
INSERT INTO genres (name) VALUES ('Dystopia');
INSERT INTO genres (name) VALUES ('Fantasy');

INSERT INTO books (title, isbn, publish_year, total_copies, available_copies, author_id)
VALUES ('Jamila', '978-5-17-000001-1', 1958, 3, 3, 1);
INSERT INTO books (title, isbn, publish_year, total_copies, available_copies, author_id)
VALUES ('The Day Lasts More Than a Hundred Years', '978-5-17-000002-2', 1980, 2, 2, 1);
INSERT INTO books (title, isbn, publish_year, total_copies, available_copies, author_id)
VALUES ('Crime and Punishment', '978-5-17-000003-3', 1866, 4, 3, 2);
INSERT INTO books (title, isbn, publish_year, total_copies, available_copies, author_id)
VALUES ('1984', '978-5-17-000004-4', 1949, 2, 2, 3);
INSERT INTO books (title, isbn, publish_year, total_copies, available_copies, author_id)
VALUES ('Animal Farm', '978-5-17-000005-5', 1945, 1, 1, 3);
INSERT INTO books (title, isbn, publish_year, total_copies, available_copies, author_id)
VALUES ('Harry Potter and the Philosopher''s Stone', '978-5-17-000006-6', 1997, 5, 5, 4);

INSERT INTO book_genres (book_id, genre_id) VALUES (1, 1);
INSERT INTO book_genres (book_id, genre_id) VALUES (1, 2);
INSERT INTO book_genres (book_id, genre_id) VALUES (2, 1);
INSERT INTO book_genres (book_id, genre_id) VALUES (3, 1);
INSERT INTO book_genres (book_id, genre_id) VALUES (3, 2);
INSERT INTO book_genres (book_id, genre_id) VALUES (4, 3);
INSERT INTO book_genres (book_id, genre_id) VALUES (5, 3);
INSERT INTO book_genres (book_id, genre_id) VALUES (6, 4);

INSERT INTO readers (full_name, email) VALUES ('Aibek Toktogulov', 'aibek@mail.kg');
INSERT INTO readers (full_name, email) VALUES ('Aizada Asanova', 'aizada@mail.kg');
INSERT INTO readers (full_name, email) VALUES ('Nurlan Bekov', 'nurlan@mail.kg');

-- одна книга уже на руках (поэтому у Crime and Punishment available = 3)
INSERT INTO loans (book_id, reader_id, loan_date, return_date) VALUES (3, 1, '2026-12-01', NULL);
INSERT INTO loans (book_id, reader_id, loan_date, return_date) VALUES (4, 2, '2026-11-20', '2026-12-05');
