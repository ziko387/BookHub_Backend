package com.example.book_Hub_Backend.models;

import jakarta.persistence.*;
//import jdk.jfr.Percentage;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.security.PrivateKey;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Commissions")
public class Commission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

   @OneToOne
    @JoinColumn(name = "Purchase_id", unique = true)
   private  Purchase purchase;

    @Column(nullable = false,precision = 12,scale = 3)
    private BigDecimal amount;


    private BigDecimal percentage = new BigDecimal("0.20");
}
