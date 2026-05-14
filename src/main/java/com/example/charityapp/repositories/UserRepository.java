package com.example.charityapp.repositories;

import com.example.charityapp.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // ✅ Recherche par email
    Optional<User> findByEmail(String email);

    // ✅ Vérifier si email existe
    boolean existsByEmail(String email);

    // ✅ Organisations en attente
    List<User> findByUserTypeAndActiveFalse(String userType);

    // ✅ Organisations validées
    List<User> findByUserTypeAndActiveTrue(String userType);

    // ✅ Tous les donateurs
    List<User> findByUserType(String userType);
}