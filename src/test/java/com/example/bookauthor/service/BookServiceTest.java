package com.example.bookauthor.service;

import com.example.bookauthor.entity.Author;
import com.example.bookauthor.entity.Book;
import com.example.bookauthor.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock private BookRepository bookRepository;
    @Mock private AuthorService authorService;
    @InjectMocks private BookService bookService;

    @Test
    void save_assignsAuthorAndPersists() {
        Author author = new Author("A1", "a1@example.com", "UK");
        author.setId(1L);
        Book book = new Book("Title", "Genre", 2020, new BigDecimal("100"), null);

        when(authorService.findById(1L)).thenReturn(author);
        when(bookRepository.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0));

        Book saved = bookService.save(book, 1L);

        assertThat(saved.getAuthor()).isEqualTo(author);
        verify(bookRepository).save(book);
    }

    @Test
    void update_updatesFieldsAndAuthor() {
        Author oldAuthor = new Author("A1", "a1@example.com", "UK"); oldAuthor.setId(1L);
        Author newAuthor = new Author("A2", "a2@example.com", "US"); newAuthor.setId(2L);
        Book existing = new Book("Old Title", "Old Genre", 2010, new BigDecimal("50"), oldAuthor);
        existing.setId(10L);

        Book updated = new Book("New Title", "New Genre", 2022, new BigDecimal("200"), null);

        when(bookRepository.findById(10L)).thenReturn(Optional.of(existing));
        when(authorService.findById(2L)).thenReturn(newAuthor);
        when(bookRepository.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0));

        Book result = bookService.update(10L, updated, 2L);

        assertThat(result.getTitle()).isEqualTo("New Title");
        assertThat(result.getGenre()).isEqualTo("New Genre");
        assertThat(result.getPublishedYear()).isEqualTo(2022);
        assertThat(result.getPrice()).isEqualByComparingTo("200");
        assertThat(result.getAuthor()).isEqualTo(newAuthor);
    }
}
