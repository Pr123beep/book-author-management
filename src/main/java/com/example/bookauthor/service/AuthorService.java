package com.example.bookauthor.service;

import com.example.bookauthor.entity.Author;
import com.example.bookauthor.exception.DuplicateResourceException;
import com.example.bookauthor.exception.ResourceNotFoundException;
import com.example.bookauthor.repository.AuthorRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Transactional(readOnly = true)
    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Author> findAllWithBooks() {
        return authorRepository.findAllWithBooks();
    }

    @Transactional(readOnly = true)
    public Author findById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id " + id));
    }

    public Author save(Author author) {
        if (author.getId() == null
                && authorRepository.existsByEmailIgnoreCase(author.getEmail())) {
            throw new DuplicateResourceException(
                    "An author with email '" + author.getEmail() + "' already exists");
        }
        try {
            return authorRepository.save(author);
        } catch (DataIntegrityViolationException ex) {
            throw new DuplicateResourceException(
                    "Could not save author due to a data integrity violation: "
                            + ex.getMostSpecificCause().getMessage());
        }
    }

    public Author update(Long id, Author updated) {
        Author existing = findById(id);
        // If email changed, ensure no other author has that email.
        if (!existing.getEmail().equalsIgnoreCase(updated.getEmail())
                && authorRepository.existsByEmailIgnoreCase(updated.getEmail())) {
            throw new DuplicateResourceException(
                    "Another author already uses email '" + updated.getEmail() + "'");
        }
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setCountry(updated.getCountry());
        try {
            return authorRepository.save(existing);
        } catch (DataIntegrityViolationException ex) {
            throw new DuplicateResourceException(
                    "Could not update author: " + ex.getMostSpecificCause().getMessage());
        }
    }
}
