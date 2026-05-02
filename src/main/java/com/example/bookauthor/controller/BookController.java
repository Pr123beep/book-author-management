package com.example.bookauthor.controller;

import com.example.bookauthor.entity.Book;
import com.example.bookauthor.exception.DuplicateResourceException;
import com.example.bookauthor.exception.ResourceNotFoundException;
import com.example.bookauthor.service.AuthorService;
import com.example.bookauthor.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    /* ---------- READ (uses INNER JOIN custom query) ---------- */
    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", bookService.findAllJoined());
        return "books/list";
    }

    /* ---------- CREATE (form) ---------- */
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("formAction", "/books");
        model.addAttribute("pageTitle", "Add New Book");
        return "books/form";
    }

    /* ---------- CREATE (submit) ---------- */
    @PostMapping
    public String create(@Valid @ModelAttribute("book") Book book,
                         BindingResult bindingResult,
                         @RequestParam("authorId") Long authorId,
                         Model model,
                         RedirectAttributes ra) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("formAction", "/books");
            model.addAttribute("pageTitle", "Add New Book");
            model.addAttribute("selectedAuthorId", authorId);
            return "books/form";
        }
        try {
            Book saved = bookService.save(book, authorId);
            ra.addFlashAttribute("successMessage", "Book '" + saved.getTitle() + "' created");
            return "redirect:/books";
        } catch (DuplicateResourceException | ResourceNotFoundException ex) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("formAction", "/books");
            model.addAttribute("pageTitle", "Add New Book");
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("selectedAuthorId", authorId);
            return "books/form";
        }
    }

    /* ---------- UPDATE (form) ---------- */
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id);
        model.addAttribute("book", book);
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("selectedAuthorId", book.getAuthor() != null ? book.getAuthor().getId() : null);
        model.addAttribute("formAction", "/books/" + id);
        model.addAttribute("pageTitle", "Edit Book");
        return "books/form";
    }

    /* ---------- UPDATE (submit) ---------- */
    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("book") Book book,
                         BindingResult bindingResult,
                         @RequestParam("authorId") Long authorId,
                         Model model,
                         RedirectAttributes ra) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("formAction", "/books/" + id);
            model.addAttribute("pageTitle", "Edit Book");
            model.addAttribute("selectedAuthorId", authorId);
            return "books/form";
        }
        try {
            bookService.update(id, book, authorId);
            ra.addFlashAttribute("successMessage", "Book updated");
            return "redirect:/books";
        } catch (DuplicateResourceException | ResourceNotFoundException ex) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("formAction", "/books/" + id);
            model.addAttribute("pageTitle", "Edit Book");
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("selectedAuthorId", authorId);
            return "books/form";
        }
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public String handleNotFound(ResourceNotFoundException ex, RedirectAttributes ra) {
        ra.addFlashAttribute("errorMessage", ex.getMessage());
        return "redirect:/books";
    }
}
