package com.example.bookauthor.dto;

import java.math.BigDecimal;

public class BookAuthorView {

    private Long bookId;
    private String title;
    private String genre;
    private Integer publishedYear;
    private BigDecimal price;
    private Long authorId;
    private String authorName;
    private String authorCountry;

    public BookAuthorView(Long bookId, String title, String genre, Integer publishedYear,
                          BigDecimal price, Long authorId, String authorName, String authorCountry) {
        this.bookId = bookId;
        this.title = title;
        this.genre = genre;
        this.publishedYear = publishedYear;
        this.price = price;
        this.authorId = authorId;
        this.authorName = authorName;
        this.authorCountry = authorCountry;
    }

    public Long getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public Integer getPublishedYear() { return publishedYear; }
    public BigDecimal getPrice() { return price; }
    public Long getAuthorId() { return authorId; }
    public String getAuthorName() { return authorName; }
    public String getAuthorCountry() { return authorCountry; }
}
