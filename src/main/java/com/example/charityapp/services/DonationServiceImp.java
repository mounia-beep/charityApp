package com.example.charityapp.services;

import com.example.charityapp.entities.CharityAction;
import com.example.charityapp.entities.Donation;
import com.example.charityapp.repositories.DonationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DonationServiceImp implements DonationService {

    @Autowired
    private DonationRepository donationRepository;

    @Autowired
    private CharityActionService charityActionService;

    @Override
    public Donation makeDonation(Donation donation) {
        donation.setDonationDate(LocalDateTime.now());
        donation.setPaymentStatus("PENDING");
        Donation savedDonation = donationRepository.save(donation);

        // Mettre à jour le montant collecté après confirmation
        return savedDonation;
    }

    @Override
    public Donation confirmDonation(Long donationId, String transactionId) {
        Donation donation = donationRepository.findById(donationId).orElse(null);
        if (donation != null) {
            donation.setPaymentStatus("COMPLETED");
            donation.setTransactionId(transactionId);
            Donation updated = donationRepository.save(donation);

            // Mettre à jour le montant de l'action
            updateActionAmount(donation.getCharityActionId());
            return updated;
        }
        throw new RuntimeException("Don non trouvé");
    }

    private void updateActionAmount(Long actionId) {
        BigDecimal total = getTotalDonationsByAction(actionId);
        CharityAction action = charityActionService.findById(actionId);
        if (action != null) {
            action.setCurrentAmount(total);
            charityActionService.updateAction(actionId, action);
        }
    }

    @Override
    public List<Donation> getDonationsByUser(Long userId) {
        return donationRepository.findByUserId(userId);
    }

    @Override
    public List<Donation> getDonationsByAction(Long actionId) {
        return donationRepository.findByCharityActionId(actionId);
    }

    @Override
    public List<Donation> getDonationsByOrganization(Long organizationId) {
        return donationRepository.findByOrganizationId(organizationId);
    }

    @Override
    public BigDecimal getTotalDonationsByAction(Long actionId) {
        List<Donation> donations = donationRepository.findByCharityActionIdAndPaymentStatus(
                actionId, "COMPLETED");
        return donations.stream()
                .map(Donation::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public BigDecimal getTotalDonationsByOrganization(Long organizationId) {
        List<Donation> donations = donationRepository.findByOrganizationId(organizationId);
        return donations.stream()
                .filter(d -> d.getPaymentStatus().equals("COMPLETED"))
                .map(Donation::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    @Override
    public List<Donation> getAllDonations() {
        return donationRepository.findAll();
    }

    @Override
    public Map<String, Object> getGlobalStatistics() {
        Map<String, Object> stats = new HashMap<>();

        // Nombre total de dons
        long totalDonations = donationRepository.count();
        stats.put("totalDonations", totalDonations);

        // Montant total des dons (uniquement les COMPLETED)
        List<Donation> completedDonations = donationRepository.findByPaymentStatus("COMPLETED");
        BigDecimal totalAmount = completedDonations.stream()
                .map(Donation::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        stats.put("totalAmount", totalAmount);

        // Montant moyen par don
        BigDecimal averageAmount = BigDecimal.ZERO;
        if (totalDonations > 0) {
            averageAmount = totalAmount.divide(new BigDecimal(totalDonations), 2, BigDecimal.ROUND_HALF_UP);
        }
        stats.put("averageAmount", averageAmount);

        // Nombre de dons par mois (les 6 derniers mois)
        Map<String, Long> donationsByMonth = getDonationsByMonth();
        stats.put("donationsByMonth", donationsByMonth);

        // Top 5 des actions les plus financées
        stats.put("topActions", getTopActions());

        return stats;
    }

    private Map<String, Long> getDonationsByMonth() {
        Map<String, Long> result = new HashMap<>();
        LocalDateTime now = LocalDateTime.now();

        for (int i = 0; i < 6; i++) {
            LocalDateTime start = now.minusMonths(i + 1).withDayOfMonth(1);
            LocalDateTime end = now.minusMonths(i).withDayOfMonth(1);

            long count = donationRepository.countByDonationDateBetween(start, end);
            String monthName = start.getMonth().toString() + " " + start.getYear();
            result.put(monthName, count);
        }

        return result;
    }

    private List<Object[]> getTopActions() {
        // Retourne les 5 actions avec le plus de dons
        return donationRepository.findTop5ActionsByDonationCount();
    }
}
