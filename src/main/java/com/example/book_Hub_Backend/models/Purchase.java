package com.example.book_Hub_Backend.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Purchase", uniqueConstraints = {
        @UniqueConstraint(
             //name = "purcahse_action",
             columnNames = {"Reader_id","Book_id"}
        )
}
)
public class Purchase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @ManyToOne
    @JoinColumn(name ="Reader_id")
    private  Reader reader;

    @ManyToOne
    @JoinColumn(name ="Book_id")
    private Books books;

    @OneToOne
    @JoinColumn(name ="Payment_id")
    private  Payment payment;

    @Column(nullable = false,precision = 12,scale = 3)
    private BigDecimal amount_Paid;

    private LocalDateTime Purchased_At=LocalDateTime.now();
}
