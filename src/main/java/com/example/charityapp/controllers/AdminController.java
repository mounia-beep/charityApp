package com.example.charityapp.controllers;

import com.example.charityapp.entities.User;
import com.example.charityapp.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;


    @Autowired
    private CharityActionService charityActionService;

    @Autowired
    private DonationService donationService;

    @Autowired
    private ParticipationService participationService;

    // Dashboard super-admin
    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {
        User admin = (User) session.getAttribute("user");
        if (admin == null || !admin.getUserType().equals("SUPER_ADMIN")) {
            return "redirect:/login";
        }

        List<User> pendingOrgs = userService.getPendingOrganizations();
        model.addAttribute("pendingOrgs", pendingOrgs);
        model.addAttribute("test", "Spring Boot");

        return "admin/dashboard";
    }

    // Valider une organisation
    @PostMapping("/organizations/approve/{id}")
    public String approveOrganization(@PathVariable Long id, HttpSession session) {
        User admin = (User) session.getAttribute("user");
        if (admin != null && admin.getUserType().equals("SUPER_ADMIN")) {
            userService.approveOrganization(id, admin.getId());
        }
        return "redirect:/admin/dashboard";
    }

    // Refuser une organisation
    @PostMapping("/organizations/reject/{id}")
    public String rejectOrganization(@PathVariable Long id, HttpSession session) {
        User admin = (User) session.getAttribute("user");
        if (admin != null && admin.getUserType().equals("SUPER_ADMIN")) {
            userService.rejectOrganization(id, admin.getId(), "");
        }
        return "redirect:/admin/dashboard";
    }


    // Statistiques
    @GetMapping("/statistics")
    public String statistics(HttpSession session, Model model) {
        User admin = (User) session.getAttribute("user");
        if (admin == null || !admin.getUserType().equals("SUPER_ADMIN")) {
            return "redirect:/login";
        }

        model.addAttribute("stats", donationService.getGlobalStatistics());
        return "admin/statistics";
    }
}