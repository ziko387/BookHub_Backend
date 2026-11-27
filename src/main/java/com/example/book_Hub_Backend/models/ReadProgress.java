package com.example.book_Hub_Backend.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "ReadProgress",
uniqueConstraints = {
        @UniqueConstraint(
                columnNames = {"Reader_id","Book_id"}
        )
})
public class ReadProgress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @ManyToOne
    @JoinColumn(name ="Reader_id",nullable = false)
    private  Reader reader;

    @ManyToOne
    @JoinColumn(name ="Book_id",nullable = false)
    private  Books books;

    private  Integer CurrentPage=1;
    private LocalDateTime Last_Read =LocalDateTime.now();
}
