package com.example.charityapp.controllers;

import com.example.charityapp.entities.User;
import com.example.charityapp.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    // ========== AFFICHAGE DES PAGES ==========

    // Page d'accueil
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Page d'inscription
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    // Page de connexion
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    // ========== TRAITEMENT DES FORMULAIRES ==========

    // Traitement de l'inscription
    @PostMapping("/register")
    public String register(@RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String firstName,
                           @RequestParam String lastName,
                           @RequestParam String userType,
                           // Champs pour organisation
                           @RequestParam(required = false) String organizationName,
                           @RequestParam(required = false) String taxId,
                           @RequestParam(required = false) String legalAddress,
                           @RequestParam(required = false) String primaryContact,
                           @RequestParam(required = false) String description,
                           Model model) {

        try {
            if (userType.equals("USER")) {
                // Inscription donateur
                userService.registerDonateur(email, password, firstName, lastName);
                model.addAttribute("message", "Inscription réussie ! Vous pouvez vous connecter.");
            } else if (userType.equals("ORGANIZATION")) {
                // Inscription organisation
                userService.registerOrganisation(email, password, organizationName,
                        taxId, legalAddress, primaryContact, description);
                model.addAttribute("message", "Inscription en attente de validation. Vous recevrez un email.");
            }
            return "login";

        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }

    // Traitement de la connexion
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        try {
            User user = userService.login(email, password);
            session.setAttribute("user", user);

            // Redirection selon le type d'utilisateur
            if (user.getUserType().equals("SUPER_ADMIN")) {
                return "redirect:/admin/dashboard";
            } else if (user.getUserType().equals("ORGANIZATION")) {
                return "redirect:/organization/dashboard";
            } else {
                return "redirect:/user/dashboard";
            }

        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "login";
        }
    }

    // Déconnexion
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}