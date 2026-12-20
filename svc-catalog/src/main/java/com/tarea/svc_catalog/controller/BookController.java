package com.tarea.svc_catalog.controller;

import com.tarea.svc_catalog.dto.BookRequest;
import com.tarea.svc_catalog.model.Book;
import com.tarea.svc_catalog.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping("/books")
    public Map<String, Object> saveBook(@Valid @RequestBody BookRequest dto) {
        return bookService.saveBook(dto);
    }

    @GetMapping("/books")
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/books/{isbn}")
    public Map<String, Object> getBook(@PathVariable String isbn) {
        return bookService.getBook(isbn);
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
                "status", "running",
                "service", "svc-catalog");
    }
}
