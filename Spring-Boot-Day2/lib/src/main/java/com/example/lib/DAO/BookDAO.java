package com.example.lib.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.lib.Repository.BookRepository;
import com.example.lib.model.BookEntity;

@Component
public class BookDAO {

    private final BookRepository repository;

    public BookDAO(BookRepository repository) {
        this.repository = repository;
    }

    // 1. Add Book
    public BookEntity saveBook(BookEntity book) {
        return repository.save(book);
    }

    // 2. Get All Books
    public List<BookEntity> getAllBooks() {
        return repository.findAll();
    }

    // 3. Get Book By ID
    public Optional<BookEntity> getBookById(int id) {
        return repository.findById(id);
    }

    // 4. Update Book
    public BookEntity updateBook(int id, BookEntity book) {

        book.setId(id);

        return repository.save(book);
    }

    // 5. Delete Book
    public void deleteBook(int id) {
        repository.deleteById(id);
    }

    // 6. Get Books By Author
    public List<BookEntity> getBooksByAuthor(String authorName) {
        return repository.findByAuthorName(authorName);
    }

    // 7. Get Books By Category
    public List<BookEntity> getBooksByCategory(String category) {
        return repository.findByCategory(category);
    }

    // 8. Get Available Books
    public List<BookEntity> getAvailableBooks() {
        return repository.findByAvailableCopiesGreaterThan(0);
    }

    // 9. Get Unavailable Books
    public List<BookEntity> getUnavailableBooks() {
        return repository.findByAvailableCopies(0);
    }
}