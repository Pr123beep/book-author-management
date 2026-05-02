package com.example.bookauthor.repository;

import com.example.bookauthor.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    Optional<Author> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

    @Query("SELECT a FROM Author a LEFT JOIN FETCH a.books ORDER BY a.name ASC")
    java.util.List<Author> findAllWithBooks();
}
