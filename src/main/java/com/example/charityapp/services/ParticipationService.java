package com.example.charityapp.services;

import com.example.charityapp.entities.Participation;
import java.time.LocalDateTime;
import java.util.List;

public interface ParticipationService {

    // Inscription
    Participation register(Long userId, Long actionId, boolean isVolunteer, String notes);
    Participation confirmParticipation(Long participationId);
    Participation cancelParticipation(Long participationId);
    Participation markAsAttended(Long participationId);

    // Recherche
    Participation findById(Long id);
    List<Participation> getParticipationsByUser(Long userId);
    List<Participation> getParticipationsByAction(Long actionId);
    List<Participation> getParticipationsByOrganization(Long organizationId);
    List<Participation> getVolunteersByAction(Long actionId);

    // Vérifications
    boolean isUserRegistered(Long userId, Long actionId);
    int countParticipantsByAction(Long actionId);
    int countVolunteersByAction(Long actionId);

    // Statistiques
    List<Participation> getParticipationsByStatus(String status);
    List<Participation> getParticipationsByDateRange(LocalDateTime start, LocalDateTime end);
}