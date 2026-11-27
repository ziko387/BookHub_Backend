package com.example.book_Hub_Backend.Repository;

import com.example.book_Hub_Backend.models.Books;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookRepository extends JpaRepository<Books, Long>{
    Optional<Books> findByTitle(String title);
}
