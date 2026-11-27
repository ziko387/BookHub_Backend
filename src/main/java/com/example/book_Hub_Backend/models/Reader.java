package com.example.book_Hub_Backend.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="Reader_details")
public class Reader {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @OneToOne
    @JoinColumn(name = "User_id",unique = true)
    private  User user2;

    @Column(nullable = true)
    @Enumerated(EnumType.STRING)
    private List<Books> favoriteCategory= new ArrayList<>();

}
