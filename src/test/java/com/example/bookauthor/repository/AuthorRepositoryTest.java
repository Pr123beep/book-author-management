package com.example.bookauthor.repository;

import com.example.bookauthor.entity.Author;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase
class AuthorRepositoryTest {

    @Autowired private AuthorRepository authorRepository;

    @Test
    void existsByEmail_isCaseInsensitive() {
        authorRepository.save(new Author("Test User", "Test.User@Example.com", "India"));
        assertThat(authorRepository.existsByEmailIgnoreCase("test.user@example.com")).isTrue();
        assertThat(authorRepository.existsByEmailIgnoreCase("missing@example.com")).isFalse();
    }

    @Test
    void findByEmail_returnsAuthor() {
        Author saved = authorRepository.save(new Author("Jane Doe", "jane@example.com", "USA"));
        assertThat(authorRepository.findByEmailIgnoreCase("JANE@example.com"))
                .isPresent()
                .get()
                .extracting(Author::getId)
                .isEqualTo(saved.getId());
    }
}
