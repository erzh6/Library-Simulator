# BookProject — онлайн-библиотека

Финальный проект по Spring Boot.

## Описание домена

Небольшая библиотека. Есть книги, авторы, жанры, читатели и выдачи книг.

- **Author** 1:N **Book** — у автора много книг, у книги один автор
- **Book** N:M **Genre** — книга может быть в нескольких жанрах (таблица `book_genres`)
- **Reader** 1:N **Loan** и **Book** 1:N **Loan** — выдача книги читателю

Бизнес-правила (в сервисах):
- нельзя взять книгу, если нет свободных экземпляров
- у читателя не больше 3 книг на руках одновременно
- нельзя взять одну и ту же книгу дважды, пока не вернул
- нельзя удалить автора или жанр, если к ним привязаны книги
- нельзя удалить книгу, если по ней были выдачи
- при изменении количества экземпляров нельзя сделать меньше, чем выдано
- ISBN и название жанра уникальные

## Технологии

Java 21, Spring Boot, Spring Data JPA, H2 (можно PostgreSQL), Thymeleaf + CSS, Lombok, springdoc (Swagger).

## Структура

```
model/       сущности (Book, Author, Genre, Reader, Loan)
repo/        репозитории Spring Data JPA
dto/         объекты запросов/ответов
mapper/      преобразование entity <-> dto
service/     интерфейсы сервисов и реализации (impl), бизнес-логика
exception/   свои исключения и GlobalExceptionHandler для REST
controller/  REST контроллеры (*Controller, /api/v1/...) и веб-контроллеры (*WebController, ClientController)
resources/   application.properties, schema.sql, data.sql
  templates/ HTML страницы Thymeleaf (admin/ - админка)
  static/    css/style.css
```

## Запуск

```bash
mvn spring-boot:run
```

или `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`).

Приложение: http://localhost:8080
По умолчанию H2 в памяти, таблицы и тестовые данные создаются из `schema.sql` и `data.sql` при каждом запуске.

Для PostgreSQL: `docker-compose up -d`, затем в `application.properties` раскомментировать блок PostgreSQL.

Swagger UI: http://localhost:8080/swagger-ui.html

## Эндпоинты

### Клиент (веб)
| Метод | URL | Описание |
|---|---|---|
| GET | `/` | каталог книг, поиск `?q=` по названию |
| POST | `/borrow` | взять книгу (`bookId`, `readerId`) |
| GET | `/my?readerId=` | книги читателя |
| POST | `/return/{loanId}` | вернуть книгу |

### Админка (веб)
Для книг, авторов и жанров одинаковая схема (`{x}` = `books`, `authors` или `genres`):

| Метод | URL | Описание |
|---|---|---|
| GET | `/admin/{x}` | список |
| GET | `/admin/{x}/new` | форма добавления |
| POST | `/admin/{x}/save` | сохранить новую запись |
| GET | `/admin/{x}/edit/{id}` | форма редактирования |
| POST | `/admin/{x}/update/{id}` | сохранить изменения |
| GET | `/admin/{x}/delete/{id}` | удалить (с подтверждением) |
| GET | `/admin/loans` | все выдачи книг |

### REST API
| Метод | URL | Описание |
|---|---|---|
| GET | `/api/v1/books` | все книги |
| GET | `/api/v1/books/{id}` | книга по id |
| POST | `/api/v1/books` | создать книгу |
| PUT | `/api/v1/books/{id}` | обновить книгу |
| DELETE | `/api/v1/books/{id}` | удалить книгу |
| GET | `/api/v1/authors` | все авторы |
| GET | `/api/v1/authors/all` | все авторы (native query) |
| GET | `/api/v1/authors/{id}` | автор по id |
| POST | `/api/v1/authors` | создать автора |
| PUT | `/api/v1/authors/{id}` | обновить автора |
| DELETE | `/api/v1/authors/{id}` | удалить автора |
| GET | `/api/v1/genres` | все жанры |
| GET | `/api/v1/genres/{id}` | жанр по id |
| POST | `/api/v1/genres` | создать жанр |
| PUT | `/api/v1/genres/{id}` | обновить жанр |
| DELETE | `/api/v1/genres/{id}` | удалить жанр |

Пример тела для `POST /api/v1/books`:
```json
{
  "title": "Jamila",
  "isbn": "978-5-17-000010-1",
  "publishYear": 1958,
  "totalCopies": 2,
  "authorId": 1,
  "genreIds": [1, 2]
}
```

Ошибки REST: 404 — не найдено, 409 — нарушено бизнес-правило, 400 — ошибка валидации.

## GitHub

https://github.com/USERNAME/BookProject
