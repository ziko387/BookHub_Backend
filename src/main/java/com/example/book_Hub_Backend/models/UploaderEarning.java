package com.example.book_Hub_Backend.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "UploaderEarning")
public class UploaderEarning {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @ManyToOne
    @JoinColumn(name = "Uploader_id",nullable = false)
    private Uploader uploader;

    @OneToOne
    @JoinColumn(name = "Purchase_id",unique = true)
    private Purchase purchase;

    @Column(nullable = false,precision = 12,scale = 3)
    private BigDecimal Uploader_amount_Earned;

    private  Boolean Paid =false;

}
