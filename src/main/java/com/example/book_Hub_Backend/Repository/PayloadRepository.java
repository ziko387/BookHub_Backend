package com.example.book_Hub_Backend.Repository;

import com.example.book_Hub_Backend.models.Payload;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PayloadRepository extends JpaRepository<Payload,Long> {
    Optional<Payload> findByMpesaReceiptNumber(String MpesaReceiptNumber);
}
