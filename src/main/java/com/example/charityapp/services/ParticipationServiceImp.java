package com.example.charityapp.services;

import com.example.charityapp.entities.CharityAction;
import com.example.charityapp.entities.Participation;
import com.example.charityapp.entities.User;
import com.example.charityapp.repositories.ParticipationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ParticipationServiceImp implements ParticipationService {

    @Autowired
    private ParticipationRepository participationRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private CharityActionService charityActionService;

    @Override
    public Participation register(Long userId, Long actionId, boolean isVolunteer, String notes) {
        // Vérifier si déjà inscrit
        if (isUserRegistered(userId, actionId)) {
            throw new RuntimeException("Vous êtes déjà inscrit à cette action");
        }

        // Vérifier si l'action existe et est active
        CharityAction action = charityActionService.findById(actionId);
        if (action == null) {
            throw new RuntimeException("Action non trouvée");
        }
        if (!action.getStatus().equals("ACTIVE")) {
            throw new RuntimeException("Cette action n'est pas disponible");
        }

        // Vérifier si l'utilisateur existe
        User user = userService.findById(userId);
        if (user == null) {
            throw new RuntimeException("Utilisateur non trouvé");
        }

        Participation participation = new Participation();
        participation.setUserId(userId);
        participation.setCharityActionId(actionId);
        participation.setRegistrationDate(LocalDateTime.now());
        participation.setStatus("REGISTERED");
        participation.setVolunteer(isVolunteer);
        participation.setNotes(notes);

        return participationRepository.save(participation);
    }

    @Override
    public Participation confirmParticipation(Long participationId) {
        Participation participation = findById(participationId);
        if (participation != null) {
            participation.setStatus("CONFIRMED");
            return participationRepository.save(participation);
        }
        throw new RuntimeException("Participation non trouvée");
    }

    @Override
    public Participation cancelParticipation(Long participationId) {
        Participation participation = findById(participationId);
        if (participation != null) {
            participation.setStatus("CANCELLED");
            return participationRepository.save(participation);
        }
        throw new RuntimeException("Participation non trouvée");
    }

    @Override
    public Participation markAsAttended(Long participationId) {
        Participation participation = findById(participationId);
        if (participation != null) {
            participation.setStatus("ATTENDED");
            return participationRepository.save(participation);
        }
        throw new RuntimeException("Participation non trouvée");
    }

    @Override
    public Participation findById(Long id) {
        return participationRepository.findById(id).orElse(null);
    }

    @Override
    public List<Participation> getParticipationsByUser(Long userId) {
        return participationRepository.findByUserId(userId);
    }

    @Override
    public List<Participation> getParticipationsByAction(Long actionId) {
        return participationRepository.findByCharityActionId(actionId);
    }

    @Override
    public List<Participation> getParticipationsByOrganization(Long organizationId) {
        return participationRepository.findByOrganizationId(organizationId);
    }

    @Override
    public List<Participation> getVolunteersByAction(Long actionId) {
        return participationRepository.findByCharityActionIdAndVolunteerTrue(actionId);
    }

    @Override
    public boolean isUserRegistered(Long userId, Long actionId) {
        return participationRepository.existsByUserIdAndCharityActionId(userId, actionId);
    }

    @Override
    public int countParticipantsByAction(Long actionId) {
        return participationRepository.countByCharityActionId(actionId);
    }

    @Override
    public int countVolunteersByAction(Long actionId) {
        return participationRepository.countByCharityActionIdAndVolunteerTrue(actionId);
    }

    @Override
    public List<Participation> getParticipationsByStatus(String status) {
        return participationRepository.findByStatus(status);
    }

    @Override
    public List<Participation> getParticipationsByDateRange(LocalDateTime start, LocalDateTime end) {
        return participationRepository.findByRegistrationDateBetween(start, end);
    }
}