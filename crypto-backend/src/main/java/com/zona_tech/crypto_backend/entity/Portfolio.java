package com.zona_tech.crypto_backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "portfolios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private String coinId; // Ex: bitcoin, ethereum
    private String symbol; // Ex: BTC, ETH

    private BigDecimal amountOwned;
    private BigDecimal totalInvestedBrl;

    // Este campo ajuda a buscar sem carregar o User todo
    @Column(name = "firebase_uid")
    private String firebaseUid;
}