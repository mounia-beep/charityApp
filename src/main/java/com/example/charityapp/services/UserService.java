package com.example.charityapp.services;

import com.example.charityapp.entities.User;
import java.util.List;

public interface UserService {

    // Inscription
    User registerDonateur(String email, String password, String firstName, String lastName);
    User registerOrganisation(String email, String password, String organizationName,
                              String taxId, String legalAddress, String primaryContact,
                              String description);

    // Connexion
    User login(String email, String password);

    // Recherche
    User findByEmail(String email);
    User findById(Long id);

    // Profil
    User updateProfile(Long id, User updatedUser);

    // Gestion organisations (pour super-admin)
    List<User> getPendingOrganizations();
    User approveOrganization(Long orgId, Long adminId);
    User rejectOrganization(Long orgId, Long adminId, String reason);
}