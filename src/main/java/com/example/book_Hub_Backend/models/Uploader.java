package com.example.book_Hub_Backend.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Uploader_details")
public class Uploader {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "User_id",unique = true)
    private  User user1;

    @Column(nullable = false)
    private String MpesaNumber;
    @Column(nullable = true)
    private  String ProfileImageUrl;
    private Boolean  verified =false;
    private Boolean Registration_Paid =false;
    private LocalDateTime registered_at = LocalDateTime.now();


}
