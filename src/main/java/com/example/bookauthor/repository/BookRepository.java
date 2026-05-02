package com.example.bookauthor.repository;

import com.example.bookauthor.dto.BookAuthorView;
import com.example.bookauthor.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Custom INNER JOIN query between Book and Author returning a flat
     * projection (DTO) that the JSP listing page consumes.
     * Uses JPQL constructor expression with the Book -> Author association.
     */
    @Query("""
           SELECT new com.example.bookauthor.dto.BookAuthorView(
                  b.id, b.title, b.genre, b.publishedYear, b.price,
                  a.id, a.name, a.country)
           FROM   Book b
           INNER JOIN b.author a
           ORDER BY a.name ASC, b.title ASC
           """)
    List<BookAuthorView> findAllBookAuthorJoined();

    /**
     * Same idea but filtered by author id - useful for an author detail page.
     */
    @Query("""
           SELECT new com.example.bookauthor.dto.BookAuthorView(
                  b.id, b.title, b.genre, b.publishedYear, b.price,
                  a.id, a.name, a.country)
           FROM   Book b
           INNER JOIN b.author a
           WHERE  a.id = :authorId
           ORDER BY b.title ASC
           """)
    List<BookAuthorView> findByAuthorIdJoined(@Param("authorId") Long authorId);

    List<Book> findByAuthorId(Long authorId);
}
