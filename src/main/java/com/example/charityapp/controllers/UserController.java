package com.example.charityapp.controllers;

import com.example.charityapp.entities.User;
import com.example.charityapp.services.DonationService;
import com.example.charityapp.services.ParticipationService;
import com.example.charityapp.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private DonationService donationService;

    @Autowired
    private ParticipationService participationService;

    // Dashboard donateur
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !user.getUserType().equals("USER")) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);
        model.addAttribute("donations", donationService.getDonationsByUser(user.getId()));
        model.addAttribute("participations", participationService.getParticipationsByUser(user.getId()));

        return "user/dashboard";
    }

    // Modifier profil
    @GetMapping("/profile")
    public String showProfile(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);
        return "user/profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(@ModelAttribute User updatedUser,
                                HttpSession session,
                                Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        try {
            User saved = userService.updateProfile(user.getId(), updatedUser);
            session.setAttribute("user", saved);
            model.addAttribute("success", "Profil mis à jour !");
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }

        return "user/profile";
    }

    // Historique des dons
    @GetMapping("/donations")
    public String donationHistory(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("donations", donationService.getDonationsByUser(user.getId()));
        return "user/donations";
    }

    // Historique des participations
    @GetMapping("/participations")
    public String participationHistory(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("participations", participationService.getParticipationsByUser(user.getId()));
        return "user/participations";
    }
}