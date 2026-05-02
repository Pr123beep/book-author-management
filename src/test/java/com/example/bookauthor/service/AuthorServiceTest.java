package com.example.bookauthor.service;

import com.example.bookauthor.entity.Author;
import com.example.bookauthor.exception.DuplicateResourceException;
import com.example.bookauthor.exception.ResourceNotFoundException;
import com.example.bookauthor.repository.AuthorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock private AuthorRepository authorRepository;
    @InjectMocks private AuthorService authorService;

    @Test
    void save_persistsNewAuthor_whenEmailUnique() {
        Author input = new Author("Alice", "alice@example.com", "UK");
        when(authorRepository.existsByEmailIgnoreCase("alice@example.com")).thenReturn(false);
        when(authorRepository.save(any(Author.class))).thenAnswer(inv -> {
            Author a = inv.getArgument(0);
            a.setId(1L);
            return a;
        });

        Author saved = authorService.save(input);

        assertThat(saved.getId()).isEqualTo(1L);
        assertThat(saved.getName()).isEqualTo("Alice");
        verify(authorRepository).save(input);
    }

    @Test
    void save_throwsDuplicate_whenEmailAlreadyExists() {
        Author input = new Author("Alice", "alice@example.com", "UK");
        when(authorRepository.existsByEmailIgnoreCase("alice@example.com")).thenReturn(true);

        assertThatThrownBy(() -> authorService.save(input))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessageContaining("alice@example.com");

        verify(authorRepository, never()).save(any());
    }

    @Test
    void findById_throwsNotFound_whenMissing() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authorService.findById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void update_updatesExistingAuthor() {
        Author existing = new Author("Old Name", "old@example.com", "UK");
        existing.setId(5L);

        Author updated = new Author("New Name", "new@example.com", "USA");

        when(authorRepository.findById(5L)).thenReturn(Optional.of(existing));
        when(authorRepository.existsByEmailIgnoreCase("new@example.com")).thenReturn(false);
        when(authorRepository.save(any(Author.class))).thenAnswer(inv -> inv.getArgument(0));

        Author result = authorService.update(5L, updated);

        assertThat(result.getName()).isEqualTo("New Name");
        assertThat(result.getEmail()).isEqualTo("new@example.com");
        assertThat(result.getCountry()).isEqualTo("USA");
    }
}
