package com.example.bookauthor.service;

import com.example.bookauthor.dto.BookAuthorView;
import com.example.bookauthor.entity.Author;
import com.example.bookauthor.entity.Book;
import com.example.bookauthor.exception.DuplicateResourceException;
import com.example.bookauthor.exception.ResourceNotFoundException;
import com.example.bookauthor.repository.BookRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorService authorService;

    public BookService(BookRepository bookRepository, AuthorService authorService) {
        this.bookRepository = bookRepository;
        this.authorService = authorService;
    }

    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<BookAuthorView> findAllJoined() {
        return bookRepository.findAllBookAuthorJoined();
    }

    @Transactional(readOnly = true)
    public List<BookAuthorView> findByAuthorIdJoined(Long authorId) {
        return bookRepository.findByAuthorIdJoined(authorId);
    }

    @Transactional(readOnly = true)
    public Book findById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + id));
    }

    public Book save(Book book, Long authorId) {
        Author author = authorService.findById(authorId);
        book.setAuthor(author);
        try {
            return bookRepository.save(book);
        } catch (DataIntegrityViolationException ex) {
            throw new DuplicateResourceException(
                    "Could not save book: " + ex.getMostSpecificCause().getMessage());
        }
    }

    public Book update(Long id, Book updated, Long authorId) {
        Book existing = findById(id);
        Author author = authorService.findById(authorId);
        existing.setTitle(updated.getTitle());
        existing.setGenre(updated.getGenre());
        existing.setPublishedYear(updated.getPublishedYear());
        existing.setPrice(updated.getPrice());
        existing.setAuthor(author);
        try {
            return bookRepository.save(existing);
        } catch (DataIntegrityViolationException ex) {
            throw new DuplicateResourceException(
                    "Could not update book: " + ex.getMostSpecificCause().getMessage());
        }
    }
}
