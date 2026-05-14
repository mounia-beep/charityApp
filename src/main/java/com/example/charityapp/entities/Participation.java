package com.example.charityapp.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "participations")
public class Participation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_inscription")
    private LocalDateTime registrationDate;

    @Column(name = "statut")
    private String status;

    @Column(name = "notes", length = 1000)
    private String notes;

    @Column(name = "est_benevole")
    private boolean volunteer;

    @Column(name = "utilisateur_id", nullable = false)
    private Long userId;

    @Column(name = "action_caritative_id", nullable = false)
    private Long charityActionId;
}


