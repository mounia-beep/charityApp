package com.example.charityapp.repositories;

import com.example.charityapp.entities.Donation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface DonationRepository extends JpaRepository<Donation, Long> {

    // ✅ Recherche par utilisateur
    List<Donation> findByUserId(Long userId);

    // ✅ Recherche par action
    List<Donation> findByCharityActionId(Long charityActionId);




    // ✅ Recherche par action et statut
    List<Donation> findByCharityActionIdAndPaymentStatus(Long charityActionId, String paymentStatus);

    // ✅ Recherche par organisation (via action)
    @Query("SELECT d FROM Donation d WHERE d.charityActionId IN " +
            "(SELECT c.id FROM CharityAction c WHERE c.organizationId = :organizationId)")
    List<Donation> findByOrganizationId(@Param("organizationId") Long organizationId);
    // ✅ Recherche par statut
    List<Donation> findByPaymentStatus(String paymentStatus);

    // ⭐ NOUVEAU : Compter les dons entre deux dates
    long countByDonationDateBetween(LocalDateTime start, LocalDateTime end);

    // ⭐ NOUVEAU : Top 5 actions par nombre de dons
    @Query("SELECT d.charityActionId, COUNT(d) FROM Donation d " +
            "WHERE d.paymentStatus = 'COMPLETED' " +
            "GROUP BY d.charityActionId " +
            "ORDER BY COUNT(d) DESC")
    List<Object[]> findTop5ActionsByDonationCount();
}