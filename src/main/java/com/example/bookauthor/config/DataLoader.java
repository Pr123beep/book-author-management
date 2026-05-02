package com.example.bookauthor.config;

import com.example.bookauthor.entity.Author;
import com.example.bookauthor.entity.Book;
import com.example.bookauthor.repository.AuthorRepository;
import com.example.bookauthor.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataLoader implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public DataLoader(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        if (authorRepository.count() > 0) {
            log.info("Sample data already loaded - skipping seeding.");
            return;
        }

        // ---- 10 Authors ----
        List<Author> authors = List.of(
                new Author("J.K. Rowling",        "jk.rowling@example.com",        "United Kingdom"),
                new Author("George R. R. Martin", "grr.martin@example.com",        "United States"),
                new Author("J.R.R. Tolkien",      "jrr.tolkien@example.com",       "United Kingdom"),
                new Author("Agatha Christie",     "agatha.christie@example.com",   "United Kingdom"),
                new Author("Stephen King",        "stephen.king@example.com",      "United States"),
                new Author("Dan Brown",           "dan.brown@example.com",         "United States"),
                new Author("Haruki Murakami",     "haruki.murakami@example.com",   "Japan"),
                new Author("Paulo Coelho",        "paulo.coelho@example.com",      "Brazil"),
                new Author("Chetan Bhagat",       "chetan.bhagat@example.com",     "India"),
                new Author("Arundhati Roy",       "arundhati.roy@example.com",     "India")
        );
        authorRepository.saveAll(authors);
        log.info("Inserted {} authors", authors.size());

        // ---- 10 Books (one per author, demonstrating @ManyToOne) ----
        List<Book> books = List.of(
                new Book("Harry Potter and the Philosopher's Stone", "Fantasy",  1997, new BigDecimal("499.00"), authors.get(0)),
                new Book("A Game of Thrones",                         "Fantasy",  1996, new BigDecimal("799.00"), authors.get(1)),
                new Book("The Lord of the Rings",                     "Fantasy",  1954, new BigDecimal("899.00"), authors.get(2)),
                new Book("Murder on the Orient Express",              "Mystery",  1934, new BigDecimal("299.00"), authors.get(3)),
                new Book("The Shining",                                "Horror",   1977, new BigDecimal("399.00"), authors.get(4)),
                new Book("The Da Vinci Code",                          "Thriller", 2003, new BigDecimal("499.00"), authors.get(5)),
                new Book("Norwegian Wood",                             "Fiction",  1987, new BigDecimal("450.00"), authors.get(6)),
                new Book("The Alchemist",                              "Fiction",  1988, new BigDecimal("350.00"), authors.get(7)),
                new Book("Five Point Someone",                         "Fiction",  2004, new BigDecimal("199.00"), authors.get(8)),
                new Book("The God of Small Things",                    "Fiction",  1997, new BigDecimal("549.00"), authors.get(9))
        );
        bookRepository.saveAll(books);
        log.info("Inserted {} books", books.size());
    }
}
