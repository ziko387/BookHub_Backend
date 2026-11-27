package com.example.book_Hub_Backend.models;

import com.example.book_Hub_Backend.enums.Roles;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.security.PrivateKey;
import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="User")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String firstname;
    @Column(nullable = false)
    private  String lastname;
    @Column(nullable = false,unique = true,length = 320)
    private String email;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Roles userRoles = Roles.Reader;
    @Column(nullable = false,unique = true)
    private  String password;
    @Column(nullable = false)
    private Boolean active =true;
    private LocalDateTime created_At =LocalDateTime.now();
}

