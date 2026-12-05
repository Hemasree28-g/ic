package com.example.lib.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.lib.model.BookEntity;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<BookEntity, Integer> {

    // Retrieve books by author
    List<BookEntity> findByAuthorName(String authorName);

    // Retrieve books by category
    List<BookEntity> findByCategory(String category);

    // Retrieve books with available copies
    List<BookEntity> findByAvailableCopiesGreaterThan(int copies);

    // Retrieve books with zero available copies
    List<BookEntity> findByAvailableCopies(int availableCopies);
}