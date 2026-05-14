package com.example.charityapp.repositories;

import com.example.charityapp.entities.Participation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ParticipationRepository extends JpaRepository<Participation, Long> {

    // ✅ Recherche par utilisateur
    List<Participation> findByUserId(Long userId);

    // ✅ Recherche par action
    List<Participation> findByCharityActionId(Long charityActionId);

    // ✅ Recherche par statut
    List<Participation> findByStatus(String status);

    // ✅ Vérifier si déjà inscrit
    boolean existsByUserIdAndCharityActionId(Long userId, Long charityActionId);

    // ✅ Compter les participants d'une action
    int countByCharityActionId(Long charityActionId);

    // ✅ Compter les bénévoles d'une action
    int countByCharityActionIdAndVolunteerTrue(Long charityActionId);

    // ✅ Bénévoles d'une action
    List<Participation> findByCharityActionIdAndVolunteerTrue(Long charityActionId);

    // ✅ Recherche par organisation (via action)
    @Query("SELECT p FROM Participation p WHERE p.charityActionId IN " +
            "(SELECT c.id FROM CharityAction c WHERE c.organizationId = :organizationId)")
    List<Participation> findByOrganizationId(@Param("organizationId") Long organizationId);

    // ✅ Recherche par période
    List<Participation> findByRegistrationDateBetween(LocalDateTime start, LocalDateTime end);
}