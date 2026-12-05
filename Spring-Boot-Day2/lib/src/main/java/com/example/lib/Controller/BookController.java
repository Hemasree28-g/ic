package com.example.lib.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.lib.Service.BookService;
import com.example.lib.model.BookEntity;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    // 1. Add Book
    @PostMapping
    public BookEntity saveBook(@RequestBody BookEntity book) {
        return service.saveBook(book);
    }

    // 2. Get All Books
    @GetMapping
    public List<BookEntity> getAllBooks() {
        return service.getAllBooks();
    }

    // 3. Get Book By ID
    @GetMapping("/{id}")
    public BookEntity getBookById(@PathVariable int id) {
        return service.getBookById(id);
    }

    // 4. Update Book
    @PutMapping("/{id}")
    public BookEntity updateBook(
            @PathVariable int id,
            @RequestBody BookEntity book) {
        return service.updateBook(id, book);
    }

    // 5. Delete Book
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        service.deleteBook(id);
        return "Book deleted successfully";
    }

    // 6. Get Books By Author
    @GetMapping("/author/{authorName}")
    public List<BookEntity> getBooksByAuthor(
            @PathVariable String authorName) {
        return service.getBooksByAuthor(authorName);
    }

    // 7. Get Books By Category
    @GetMapping("/category/{category}")
    public List<BookEntity> getBooksByCategory(
            @PathVariable String category) {
        return service.getBooksByCategory(category);
    }

    // 8. Get Available Books
    @GetMapping("/available")
    public List<BookEntity> getAvailableBooks() {
        return service.getAvailableBooks();
    }

    // 9. Get Unavailable Books
    @GetMapping("/unavailable")
    public List<BookEntity> getUnavailableBooks() {
        return service.getUnavailableBooks();
    }
}