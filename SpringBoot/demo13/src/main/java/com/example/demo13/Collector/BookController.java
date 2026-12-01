package com.example.demo13.Collector;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
@RequestMapping 
public class BookController {
    @GetMapping("/books")
    public String getAllBooks() {
        return "Displaying all books";
    }
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Book ID: " + id;
    }
    @GetMapping("/books/search")
    public String searchByAuthor(@RequestParam String author) {
        return "Book Author: " + author;
    }
    @PostMapping("/books")
    public String addBook(@RequestBody String book) {
        return "Book added successfully: " + book;
    }
    @PutMapping("/books/{id}")
    public String updateBook(
            @PathVariable int id,
            @RequestBody String book) {
        return "Book ID: " + id +
               " updated successfully: " + book;
    }
    @DeleteMapping("/books/{id}")
    public String deleteBook(@PathVariable int id) {
        return "Book ID: " + id + " deleted successfully";
    }
}