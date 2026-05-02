# Book & Author Management — Spring Boot + JPA + JSP

A small Spring Boot web application that manages two related entities — **Authors**
and **Books** — using JPA, Spring MVC, JSP/JSTL, and an in-memory H2 database.

It demonstrates **Create**, **Read**, and **Update** operations through a JSP
front-end, plus a custom repository method that performs an **INNER JOIN** between
`books` and `authors`.

---

## 1. Entity Relationship

```
+---------------+ 1        N +-----------+
|    Author     |<----------|   Book    |
+---------------+            +-----------+
| id (PK)       |            | id (PK)   |
| name          |            | title     |
| email (UK)    |            | genre     |
| country       |            | published_year
+---------------+            | price     |
                             | author_id (FK)
                             +-----------+
```

* `Author` ─ `@OneToMany` ─ `Book` (mapped by `author`, `cascade = ALL`,
  `orphanRemoval = true`)
* `Book` ─ `@ManyToOne` ─ `Author` (joined on `author_id`, NOT NULL)
* Unique constraint on `Author.email` to demonstrate integrity violations.

---

## 2. Tech Stack

| Layer        | Technology                                      |
|--------------|-------------------------------------------------|
| Build        | Maven, Spring Boot 3.2.5, Java 17               |
| Persistence  | Spring Data JPA, Hibernate, H2 (in-memory)      |
| Web          | Spring MVC, JSP, JSTL 3.0, Tomcat (embedded)    |
| Validation   | Jakarta Bean Validation (Hibernate Validator)   |
| Tests        | JUnit 5, Mockito, AssertJ, `@DataJpaTest`       |
| UI           | Custom CSS                                      |

---

## 3. Project Structure

```
book-author-management/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   ├── java/com/example/bookauthor/
    │   │   ├── BookAuthorApplication.java
    │   │   ├── config/         DataLoader.java          (seeds 10 + 10 rows)
    │   │   ├── controller/     HomeController, AuthorController, BookController
    │   │   ├── dto/            BookAuthorView.java      (join projection)
    │   │   ├── entity/         Author.java, Book.java
    │   │   ├── exception/      ResourceNotFoundException, DuplicateResourceException, GlobalExceptionHandler
    │   │   ├── repository/     AuthorRepository, BookRepository (custom join query)
    │   │   └── service/        AuthorService, BookService
    │   ├── resources/
    │   │   ├── application.properties
    │   │   └── static/css/style.css
    │   └── webapp/
    │       └── WEB-INF/views/
    │           ├── index.jsp
    │           ├── authors/  list.jsp, form.jsp
    │           ├── books/    list.jsp, form.jsp
    │           ├── error/    error.jsp
    │           └── fragments/header.jsp
    └── test/java/com/example/bookauthor/
        ├── repository/    AuthorRepositoryTest, BookRepositoryTest
        └── service/       AuthorServiceTest, BookServiceTest
```

---

## 4. How to Run

### Prerequisites
* JDK 17+
* Maven 3.8+ (or use the `mvnw` wrapper if you generate one)

### Run

```bash
# from the project root
mvn spring-boot:run
```

then open:

| URL                              | Description                       |
|----------------------------------|-----------------------------------|
| http://localhost:8080/           | Home page                         |
| http://localhost:8080/authors    | List all authors (with their books) |
| http://localhost:8080/authors/new| Create a new author               |
| http://localhost:8080/books      | List all books (uses INNER JOIN)  |
| http://localhost:8080/books/new  | Create a new book                 |
| http://localhost:8080/h2-console | H2 DB console (jdbc:h2:mem:bookauthordb) |

### Run Tests

```bash
mvn test
```

The test suite includes:

* `AuthorRepositoryTest`, `BookRepositoryTest` — `@DataJpaTest` integration tests
  against an embedded H2 database, including the custom JPQL inner-join query.
* `AuthorServiceTest`, `BookServiceTest` — pure unit tests using Mockito.

---

## 5. Implementation Highlights

### 5.1 Populating the Database
`DataLoader` is a `CommandLineRunner` that seeds **10 authors** and **10 books**
the first time the app starts.

### 5.2 Create Operation
* JSP form: `WEB-INF/views/authors/form.jsp` and `books/form.jsp` (uses Spring
  `<form:form>` with `modelAttribute` binding).
* Controller methods `AuthorController#create` and `BookController#create`
  receive a `@Valid @ModelAttribute` and forward to the service layer.
* Integrity violations (duplicate email, missing FK, etc.) are caught and
  surfaced back to the JSP using `BindingResult.rejectValue` or a global
  `@ControllerAdvice` (`GlobalExceptionHandler`).

### 5.3 Read Operation
* JSP view: `books/list.jsp` consumes the result of the **custom inner-join
  query**:

```java
@Query("""
       SELECT new com.example.bookauthor.dto.BookAuthorView(
              b.id, b.title, b.genre, b.publishedYear, b.price,
              a.id, a.name, a.country)
       FROM   Book b
       INNER JOIN b.author a
       ORDER BY a.name ASC, b.title ASC
       """)
List<BookAuthorView> findAllBookAuthorJoined();
```

Spring binds the result list to the view via `Model.addAttribute("books", ...)`
and JSTL `<c:forEach>` renders the table.

### 5.4 Update Operation
* `GET /authors/{id}/edit` and `GET /books/{id}/edit` populate the same form
  JSP pre-filled with current values.
* `POST /authors/{id}` / `POST /books/{id}` apply the new values to the
  managed entity inside a transactional service method, preserving the original ID.

---

## 6. Challenges & Resolutions

| Challenge | Resolution |
|-----------|-----------|
| Spring Boot 3 dropped `javax.servlet` in favour of `jakarta.*` and the old `javax.servlet.jsp.jstl` JAR no longer works. | Used `jakarta.servlet.jsp.jstl-api 3.0.0` + `org.glassfish.web:jakarta.servlet.jsp.jstl 3.0.1` and the namespace `jakarta.tags.core`. |
| Lazy `@OneToMany` from `Author` to `Book` caused `LazyInitializationException` when iterating in JSP. | Added `findAllWithBooks()` using `LEFT JOIN FETCH` on the author repository. |
| Duplicate-email integrity violations should not crash the user with a stack trace. | Service layer pre-checks `existsByEmailIgnoreCase`, catches `DataIntegrityViolationException`, and rethrows a friendly `DuplicateResourceException` that the controller maps to a field error. |
| JSP files under `src/main/webapp` were not picked up by `spring-boot:run` initially. | Added `tomcat-embed-jasper` as a runtime dependency and configured `spring.mvc.view.prefix/suffix`. |

---

## 7. Submission Checklist

* [x] Entity classes with relationships (`@OneToMany`, `@ManyToOne`).
* [x] Repository layer with `JpaRepository` + custom inner-join query.
* [x] Service layer with transactional business logic.
* [x] Controller layer for Create/Read/Update.
* [x] JSP view layer with JSTL/EL and CSS.
* [x] DataLoader populating 10 rows in each table.
* [x] Integrity-violation handling via `@ControllerAdvice`.
* [x] JUnit + Mockito tests for repository and service layers.

---

## 8. GitHub

> Replace this with the URL of the repository once pushed.

```
https://github.com/<your-username>/book-author-management
```
