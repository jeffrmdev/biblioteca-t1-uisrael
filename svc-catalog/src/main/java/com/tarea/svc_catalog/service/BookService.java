package com.tarea.svc_catalog.service;

import com.tarea.svc_catalog.dto.BookRequest;
import com.tarea.svc_catalog.model.Book;
import com.tarea.svc_catalog.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private StringRedisTemplate redis;

    @Autowired
    private ObjectMapper objectMapper;

    public Map<String, Object> saveBook(BookRequest dto) {
        Book book = new Book();

        //Asignar variables
        book.setIsbn(dto.getIsbn());
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setPublisher(dto.getPublisher());
        book.setPublicationYear(dto.getPublicationYear());
        book.setTotalStock(dto.getTotalStock());
        book.setAvailableStock(dto.getAvailableStock());
        book.setCategory(dto.getCategory());

        Book bookSaved = bookRepository.save(book);

        redis.delete("book:" + bookSaved.getIsbn());
        return Map.of(
                "message", "Book saved successfully.",
                "id", bookSaved.getId().toString());
    }

    public Map<String, Object> getBook(String isbn) {
        String cacheKey = "book:" + isbn;
        String cached = redis.opsForValue().get(cacheKey);

        if (cached != null) {
            try {
                Book data = objectMapper.readValue(cached, Book.class);
                return Map.of(
                        "source", "redis",
                        "data", data
                );
            } catch (Exception e) {
                redis.delete(cacheKey);
            }
        }

        Optional<Book> response = bookRepository.findByIsbn(isbn);

        if (response.isEmpty()) {
            return Map.of(
                    "error", "book not found",
                    "isbn", isbn
            );
        }

        Book data = response.get();

        try {
            redis.opsForValue().set(cacheKey, objectMapper.writeValueAsString(data), 60, TimeUnit.SECONDS);
        } catch (Exception e) {}

        return Map.of(
                "source", "database",
                "data", data
        );
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
}
