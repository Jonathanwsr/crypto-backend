package com.zona_tech.crypto_backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "subscriptions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private String planName; // FREE, PRO
    private String status;   // ACTIVE, CANCELED

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


    private LocalDate planStartDate;
    private LocalDate planEndDate;
    private BigDecimal amount;
    private String assasPaymentId;
    private LocalDateTime paymentAt;
}