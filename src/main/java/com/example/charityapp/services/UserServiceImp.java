package com.example.charityapp.services;

import com.example.charityapp.entities.User;
import com.example.charityapp.repositories.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service

public class UserServiceImp implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User registerDonateur(String email, String password, String firstName, String lastName) {
        // Vérifier si email existe déjà
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Cet email est déjà utilisé");
        }

        User user = new User();
        user.setEmail(email);
        user.setPassword(password); // ⚠️ Plus tard : encoder le mot de passe
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setUserType("USER");
        user.setActive(true); // Donateur actif directement
        user.setRegistrationDate(LocalDateTime.now());
        user.setAuthProvider("LOCAL");

        return userRepository.save(user);
    }

    @Override
    public User registerOrganisation(String email, String password, String organizationName,
                                     String taxId, String legalAddress, String primaryContact,
                                     String description) {
        // Vérifier si email existe déjà
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Cet email est déjà utilisé");
        }

        User org = new User();
        org.setEmail(email);
        org.setPassword(password);
        org.setUserType("ORGANIZATION");
        org.setActive(false); // En attente de validation
        org.setOrganizationName(organizationName);
        org.setTaxId(taxId);
        org.setLegalAddress(legalAddress);
        org.setPrimaryContact(primaryContact);
        org.setDescription(description);
        org.setRegistrationDate(LocalDateTime.now());
        org.setAuthProvider("LOCAL");
        org.setValidated(false);

        return userRepository.save(org);
    }

    @Override
    public User login(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // ⚠️ Plus tard : vérifier password encoder
            if (user.getPassword().equals(password)) {
                if (!user.isActive()) {
                    throw new RuntimeException("Votre compte est en attente de validation");
                }
                return user;
            }
        }
        throw new RuntimeException("Email ou mot de passe incorrect");
    }

    @Override
    public User findByEmail(String email) {
        Optional<User> user = userRepository.findByEmail(email);
        return user.orElse(null);
    }

    @Override
    public User findById(Long id) {
        Optional<User> user = userRepository.findById(id);
        return user.orElse(null);
    }

    @Override
    public User updateProfile(Long id, User updatedUser) {
        User existingUser = findById(id);
        if (existingUser != null) {
            existingUser.setFirstName(updatedUser.getFirstName());
            existingUser.setLastName(updatedUser.getLastName());
            existingUser.setPhoneNumber(updatedUser.getPhoneNumber());
            existingUser.setAddress(updatedUser.getAddress());
            existingUser.setPreferredLanguage(updatedUser.getPreferredLanguage());

            // Si c'est une organisation, mettre à jour les champs spéciaux
            if (existingUser.getUserType().equals("ORGANIZATION")) {
                existingUser.setOrganizationName(updatedUser.getOrganizationName());
                existingUser.setDescription(updatedUser.getDescription());
                existingUser.setMissionStatement(updatedUser.getMissionStatement());
            }

            return userRepository.save(existingUser);
        }
        throw new RuntimeException("Utilisateur non trouvé");
    }

    @Override
    public List<User> getPendingOrganizations() {
        return userRepository.findByUserTypeAndActiveFalse("ORGANIZATION");
    }

    @Override
    public User approveOrganization(Long orgId, Long adminId) {
        User org = findById(orgId);
        if (org != null && org.getUserType().equals("ORGANIZATION")) {
            org.setActive(true);
            org.setValidated(true);
            org.setValidationDate(LocalDateTime.now());
            org.setValidatedBy(adminId);
            return userRepository.save(org);
        }
        throw new RuntimeException("Organisation non trouvée");
    }

    @Override
    public User rejectOrganization(Long orgId, Long adminId, String reason) {
        User org = findById(orgId);
        if (org != null && org.getUserType().equals("ORGANIZATION")) {
            // Option 1 : Supprimer
            userRepository.delete(org);
            return null;

            // Option 2 : Marquer comme refusé (si tu ajoutes un champ rejected)
            // org.setRejected(true);
            // org.setRejectionReason(reason);
            // org.setRejectedBy(adminId);
            // return userRepository.save(org);
        }
        throw new RuntimeException("Organisation non trouvée");
    }
}