package com.example.bookauthor.repository;

import com.example.bookauthor.dto.BookAuthorView;
import com.example.bookauthor.entity.Author;
import com.example.bookauthor.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase
class BookRepositoryTest {

    @Autowired private BookRepository bookRepository;
    @Autowired private AuthorRepository authorRepository;
    @Autowired private TestEntityManager em;

    private Author rowling;
    private Author tolkien;

    @BeforeEach
    void setUp() {
        rowling = authorRepository.save(new Author("J.K. Rowling", "rowling@test.com", "UK"));
        tolkien = authorRepository.save(new Author("J.R.R. Tolkien", "tolkien@test.com", "UK"));

        bookRepository.save(new Book("Harry Potter", "Fantasy", 1997, new BigDecimal("499.00"), rowling));
        bookRepository.save(new Book("LOTR", "Fantasy", 1954, new BigDecimal("899.00"), tolkien));
        em.flush();
        em.clear();
    }

    @Test
    void findAllBookAuthorJoined_returnsRowsWithAuthorInfo() {
        List<BookAuthorView> rows = bookRepository.findAllBookAuthorJoined();

        assertThat(rows).hasSize(2);
        assertThat(rows).extracting(BookAuthorView::getTitle)
                        .containsExactlyInAnyOrder("Harry Potter", "LOTR");
        assertThat(rows).allSatisfy(r -> {
            assertThat(r.getAuthorName()).isNotBlank();
            assertThat(r.getAuthorCountry()).isEqualTo("UK");
        });
    }

    @Test
    void findByAuthorIdJoined_filtersToOneAuthor() {
        List<BookAuthorView> rowlingBooks = bookRepository.findByAuthorIdJoined(rowling.getId());
        assertThat(rowlingBooks).hasSize(1);
        assertThat(rowlingBooks.get(0).getTitle()).isEqualTo("Harry Potter");
        assertThat(rowlingBooks.get(0).getAuthorName()).isEqualTo("J.K. Rowling");
    }

    @Test
    void findByAuthorId_returnsAllBooksForAuthor() {
        List<Book> books = bookRepository.findByAuthorId(tolkien.getId());
        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("LOTR");
    }
}
