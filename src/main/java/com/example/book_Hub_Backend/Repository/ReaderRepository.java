package com.example.book_Hub_Backend.Repository;

import com.example.book_Hub_Backend.models.Reader;
import com.example.book_Hub_Backend.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReaderRepository extends JpaRepository<Reader,Long>{
    Optional<Reader> findByUser(User user2);
}
