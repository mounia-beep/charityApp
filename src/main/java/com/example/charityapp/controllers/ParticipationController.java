package com.example.charityapp.controllers;

import com.example.charityapp.entities.User;
import com.example.charityapp.services.CharityActionService;
import com.example.charityapp.services.ParticipationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/participations")
public class ParticipationController {

    @Autowired
    private ParticipationService participationService;

    @Autowired
    private CharityActionService charityActionService;

    // S'inscrire à une action
    @PostMapping("/register/{actionId}")
    public String register(@PathVariable Long actionId,
                           @RequestParam(defaultValue = "false") boolean isVolunteer,
                           @RequestParam(required = false) String notes,
                           HttpSession session,
                           Model model) {

        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        try {
            participationService.register(user.getId(), actionId, isVolunteer, notes);
            model.addAttribute("success", "Inscription réussie !");
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }

        return "redirect:/actions/" + actionId;
    }

    // Annuler son inscription
    @PostMapping("/cancel/{participationId}")
    public String cancel(@PathVariable Long participationId, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null) {
            participationService.cancelParticipation(participationId);
        }
        return "redirect:/user/participations";
    }
}