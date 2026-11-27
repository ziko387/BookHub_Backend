package com.example.book_Hub_Backend.Repository;

import com.example.book_Hub_Backend.models.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment ,Long> {

}
