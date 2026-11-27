package com.example.book_Hub_Backend.Repository;

import com.example.book_Hub_Backend.models.Purchase;
import com.example.book_Hub_Backend.models.Reader;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PurchaseRepository extends JpaRepository<Purchase,Long> {
    Optional<Purchase> findByReader(Reader reader);
}
