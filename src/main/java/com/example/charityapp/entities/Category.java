package com.example.charityapp.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Entity
    @Table(name = "categories")
    public class Category {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "nom", nullable = false, unique = true)
        private String name;

        @Column(name = "description")
        private String description;

        @Column(name = "icone")
        private String icon;

        @Column(name = "est_active")
        private boolean active;
    }

