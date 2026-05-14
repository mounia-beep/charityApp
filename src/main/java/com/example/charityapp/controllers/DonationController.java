package com.example.charityapp.controllers;

import com.example.charityapp.entities.Donation;
import com.example.charityapp.entities.User;
import com.example.charityapp.services.CharityActionService;
import com.example.charityapp.services.DonationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.math.BigDecimal;

@Controller
@RequestMapping("/donations")
public class DonationController {

    @Autowired
    private DonationService donationService;

    @Autowired
    private CharityActionService charityActionService;

    // Formulaire de don
    @GetMapping("/make/{actionId}")
    public String showDonationForm(@PathVariable Long actionId, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("action", charityActionService.findById(actionId));
        model.addAttribute("donation", new Donation());
        return "donations/form";
    }

    // Traitement du don
    @PostMapping("/make/{actionId}")
    public String makeDonation(@PathVariable Long actionId,
                               @RequestParam BigDecimal amount,
                               @RequestParam(required = false) String message,
                               @RequestParam(defaultValue = "false") boolean anonymous,
                               @RequestParam String paymentMethod,
                               HttpSession session,
                               Model model) {

        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        Donation donation = new Donation();
        donation.setAmount(amount);
        donation.setMessage(message);
        donation.setAnonymous(anonymous);
        donation.setPaymentMethod(paymentMethod);
        donation.setUserId(user.getId());
        donation.setCharityActionId(actionId);

        try {
            Donation saved = donationService.makeDonation(donation);
            // Rediriger vers la page de paiement (PayPal/Stripe)
            return "redirect:/payments/process/" + saved.getId();
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "donations/form";
        }
    }

    // Confirmation après paiement
    @GetMapping("/confirm/{id}")
    public String confirmDonation(@PathVariable Long id,
                                  @RequestParam String transactionId,
                                  Model model) {
        try {
            donationService.confirmDonation(id, transactionId);
            model.addAttribute("success", "Merci pour votre don !");
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "donations/confirmation";
    }
}