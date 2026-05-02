package com.example.bookauthor.controller;

import com.example.bookauthor.entity.Author;
import com.example.bookauthor.exception.DuplicateResourceException;
import com.example.bookauthor.exception.ResourceNotFoundException;
import com.example.bookauthor.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    /* ---------- READ ---------- */
    @GetMapping
    public String list(Model model) {
        model.addAttribute("authors", authorService.findAllWithBooks());
        return "authors/list";
    }

    /* ---------- CREATE (form) ---------- */
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("author", new Author());
        model.addAttribute("formAction", "/authors");
        model.addAttribute("pageTitle", "Add New Author");
        return "authors/form";
    }

    /* ---------- CREATE (submit) ---------- */
    @PostMapping
    public String create(@Valid @ModelAttribute("author") Author author,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes ra) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/authors");
            model.addAttribute("pageTitle", "Add New Author");
            return "authors/form";
        }
        try {
            Author saved = authorService.save(author);
            ra.addFlashAttribute("successMessage", "Author '" + saved.getName() + "' created");
            return "redirect:/authors";
        } catch (DuplicateResourceException ex) {
            bindingResult.rejectValue("email", "duplicate", ex.getMessage());
            model.addAttribute("formAction", "/authors");
            model.addAttribute("pageTitle", "Add New Author");
            return "authors/form";
        }
    }

    /* ---------- UPDATE (form) ---------- */
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("author", authorService.findById(id));
        model.addAttribute("formAction", "/authors/" + id);
        model.addAttribute("pageTitle", "Edit Author");
        return "authors/form";
    }

    /* ---------- UPDATE (submit) ---------- */
    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("author") Author author,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes ra) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/authors/" + id);
            model.addAttribute("pageTitle", "Edit Author");
            return "authors/form";
        }
        try {
            authorService.update(id, author);
            ra.addFlashAttribute("successMessage", "Author updated");
            return "redirect:/authors";
        } catch (DuplicateResourceException ex) {
            bindingResult.rejectValue("email", "duplicate", ex.getMessage());
            model.addAttribute("formAction", "/authors/" + id);
            model.addAttribute("pageTitle", "Edit Author");
            return "authors/form";
        }
    }

    /* ---------- Local exception handler ---------- */
    @ExceptionHandler(ResourceNotFoundException.class)
    public String handleNotFound(ResourceNotFoundException ex, RedirectAttributes ra) {
        ra.addFlashAttribute("errorMessage", ex.getMessage());
        return "redirect:/authors";
    }
}
