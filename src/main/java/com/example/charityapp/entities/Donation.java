package com.example.charityapp.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Entity
    @Table(name = "dons")
    public class Donation {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "montant", nullable = false, precision = 15, scale = 2)
        private BigDecimal amount;

        @Column(name = "date_don")
        private LocalDateTime donationDate;

        @Column(name = "mode_paiement")
        private String paymentMethod;

        @Column(name = "transaction_id")
        private String transactionId;

        @Column(name = "statut_paiement")
        private String paymentStatus;

        @Column(name = "est_anonyme")
        private boolean anonymous;

        @Column(name = "message", length = 500)
        private String message;

        @Column(name = "utilisateur_id")
        private Long userId;

        @Column(name = "action_caritative_id", nullable = false)
        private Long charityActionId;
    }


