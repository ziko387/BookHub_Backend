package com.example.book_Hub_Backend.models;

import com.example.book_Hub_Backend.enums.PaymentStatus;
import com.example.book_Hub_Backend.enums.PaymentType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;

    @ManyToOne
    @JoinColumn(name = "User_id",nullable = false)
    private  User userPay;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private PaymentType paymentType;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    @Column(nullable = false,precision = 12,scale = 3)
    private BigDecimal amount;

    private String mpesaReceiptNumber ;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID Checkout_Request_id;

    private LocalDateTime createdAt = LocalDateTime.now();




}
