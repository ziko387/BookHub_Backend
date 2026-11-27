package com.example.book_Hub_Backend.models;

import com.example.book_Hub_Backend.enums.BookCategories;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Books")
public class Books {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    private String imageUrl;
    @Column(nullable = false,length = 120)
    private String title;
    @Column(nullable = true)
    private String description;
    @Column(nullable = false)
    private BigDecimal price;
    @Column(nullable = false)
    private String file;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private BookCategories bookGenre = BookCategories.fantasy;

}

