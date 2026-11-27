package com.example.book_Hub_Backend.models;

import com.example.book_Hub_Backend.enums.PayoutStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Payload")
public class Payload {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private PayoutStatus payoutStatus= PayoutStatus.Pending;

    @ManyToOne
    @JoinColumn(name = "Uploader_id")
    private Uploader uploader;

    @OneToOne
    @JoinColumn(name = "UplaoderEarning_id")
    private UploaderEarning uploaderEarning;

    @Column(nullable = false,precision = 12,scale = 3)
    private BigDecimal payload_amount;
    @Column(nullable = true)
    private  String MpesaReceiptNumber;

    private LocalDateTime Created_At =LocalDateTime.now();


}
