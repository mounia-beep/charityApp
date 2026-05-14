package com.example.charityapp.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "mot_de_passe", nullable = false)
    private String password;

    @Column(name = "prenom")
    private String firstName;

    @Column(name = "nom")
    private String lastName;

    @Column(name = "telephone")
    private String phoneNumber;

    @Column(name = "adresse")
    private String address;

    @Column(name = "photo_profil")
    private String profilePicture;

    @Column(name = "date_inscription")
    private LocalDateTime registrationDate;

    @Column(name = "langue_preferee")
    private String preferredLanguage;

    @Column(name = "est_actif")
    private boolean active;

    @Column(name = "type_utilisateur", nullable = false)
    private String userType;

    @Column(name = "fournisseur_auth")
    private String authProvider;

    //  CHAMPS SPÉCIFIQUES AUX ORGANISATIONS

    @Column(name = "nom_organisation")
    private String organizationName;

    @Column(name = "numero_identification_fiscale")
    private String taxId;

    @Column(name = "adresse_legale")
    private String legalAddress;

    @Column(name = "contact_principal")
    private String primaryContact;

    @Column(name = "description", length = 2000)
    private String description;

    @Column(name = "declaration_mission", length = 2000)
    private String missionStatement;

    // CHAMPS DE VALIDATION

    @Column(name = "est_valide")
    private boolean validated;

    @Column(name = "date_validation")
    private LocalDateTime validationDate;

    @Column(name = "valide_par")
    private Long validatedBy;
}
