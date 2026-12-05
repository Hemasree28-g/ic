package com.example.lib.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.lib.DAO.BookDAO;
import com.example.lib.model.BookEntity;

@Service
public class BookService {

    private final BookDAO dao;

    public BookService(BookDAO dao) {
        this.dao = dao;
    }

    // 1. Add Book
    public BookEntity saveBook(BookEntity book) {

        if (book.getTotalCopies() < 0 || book.getAvailableCopies() < 0) {
            throw new IllegalArgumentException("Copies cannot be negative");
        }

        if (book.getAvailableCopies() > book.getTotalCopies()) {
            throw new IllegalArgumentException(
                    "Available copies cannot exceed total copies");
        }

        return dao.saveBook(book);
    }

    // 2. Get All Books
    public List<BookEntity> getAllBooks() {
        return dao.getAllBooks();
    }

    // 3. Get Book By ID
    public BookEntity getBookById(int id) {

        return dao.getBookById(id).orElseThrow(() -> new RuntimeException("Book not found with ID: " + id));
    }

    // 4. Update Book
    public BookEntity updateBook(int id, BookEntity book) {

        if (book.getTotalCopies() < 0 || book.getAvailableCopies() < 0) {
            throw new IllegalArgumentException("Copies cannot be negative");
        }

        if (book.getAvailableCopies() > book.getTotalCopies()) {
            throw new IllegalArgumentException(
                    "Available copies cannot exceed total copies");
        }

        getBookById(id);

        book.setId(id);

        return dao.updateBook(id, book);
    }

    // 5. Delete Book
    public void deleteBook(int id) {

        getBookById(id);

        dao.deleteBook(id);
    }

    // 6. Get Books By Author
    public List<BookEntity> getBooksByAuthor(String authorName) {
        return dao.getBooksByAuthor(authorName);
    }

    // 7. Get Books By Category
    public List<BookEntity> getBooksByCategory(String category) {
        return dao.getBooksByCategory(category);
    }

    // 8. Get Available Books
    public List<BookEntity> getAvailableBooks() {
        return dao.getAvailableBooks();
    }

    // 9. Get Unavailable Books
    public List<BookEntity> getUnavailableBooks() {
        return dao.getUnavailableBooks();
    }
}