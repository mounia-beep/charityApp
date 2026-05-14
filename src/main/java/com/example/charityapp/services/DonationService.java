package com.example.charityapp.services;

import com.example.charityapp.entities.Donation;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface DonationService {

    // Don
    Donation makeDonation(Donation donation);
    Donation confirmDonation(Long donationId, String transactionId);

    // Recherche
    List<Donation> getDonationsByUser(Long userId);
    List<Donation> getDonationsByAction(Long actionId);
    List<Donation> getDonationsByOrganization(Long organizationId);

    // Statistiques
    BigDecimal getTotalDonationsByAction(Long actionId);
    BigDecimal getTotalDonationsByOrganization(Long organizationId);
    // ⭐ NOUVEAU : Statistiques globales
    Map<String, Object> getGlobalStatistics();

    // ⭐ NOUVEAU : Pour AdminController
    List<Donation> getAllDonations();
}
