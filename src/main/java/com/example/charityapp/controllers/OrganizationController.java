package com.example.charityapp.controllers;

import com.example.charityapp.entities.CharityAction;
import com.example.charityapp.entities.User;
import com.example.charityapp.services.CharityActionService;
import com.example.charityapp.services.DonationService;
import com.example.charityapp.services.ParticipationService;
import com.example.charityapp.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/organization")
public class OrganizationController {

    @Autowired
    private UserService userService;

    @Autowired
    private CharityActionService charityActionService;

    @Autowired
    private DonationService donationService;

    @Autowired
    private ParticipationService participationService;

    // Dashboard organisation
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User org = (User) session.getAttribute("user");
        if (org == null || !org.getUserType().equals("ORGANIZATION")) {
            return "redirect:/login";
        }

        // Vérifier si le compte est validé
        if (!org.isActive()) {
            model.addAttribute("message", "Votre compte est en attente de validation.");
            return "organization/pending";
        }

        List<CharityAction> actions = charityActionService.getActionsByOrganization(org.getId());

        model.addAttribute("organization", org);
        model.addAttribute("actions", actions);
        model.addAttribute("totalDonations", donationService.getTotalDonationsByOrganization(org.getId()));

        return "organization/dashboard";
    }

    // Créer une action
    @GetMapping("/actions/create")
    public String showCreateActionForm(Model model) {
        model.addAttribute("action", new CharityAction());
        return "organization/create-action";
    }

    @PostMapping("/actions/create")
    public String createAction(@ModelAttribute CharityAction action,
                               HttpSession session,
                               Model model) {
        User org = (User) session.getAttribute("user");
        if (org == null) {
            return "redirect:/login";
        }

        action.setOrganizationId(org.getId());

        try {
            charityActionService.createAction(action);
            return "redirect:/organization/dashboard";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "organization/create-action";
        }
    }

    // Modifier une action
    @GetMapping("/actions/edit/{id}")
    public String showEditActionForm(@PathVariable Long id, HttpSession session, Model model) {
        User org = (User) session.getAttribute("user");
        if (org == null) {
            return "redirect:/login";
        }

        CharityAction action = charityActionService.findById(id);
        if (action == null || !action.getOrganizationId().equals(org.getId())) {
            return "redirect:/organization/dashboard";
        }

        model.addAttribute("action", action);
        return "organization/edit-action";
    }

    @PostMapping("/actions/edit/{id}")
    public String updateAction(@PathVariable Long id,
                               @ModelAttribute CharityAction action,
                               HttpSession session,
                               Model model) {
        User org = (User) session.getAttribute("user");
        if (org == null) {
            return "redirect:/login";
        }

        try {
            charityActionService.updateAction(id, action);
            return "redirect:/organization/dashboard";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "organization/edit-action";
        }
    }

    // Archiver une action
    @PostMapping("/actions/archive/{id}")
    public String archiveAction(@PathVariable Long id, HttpSession session) {
        User org = (User) session.getAttribute("user");
        if (org != null) {
            charityActionService.archiveAction(id);
        }
        return "redirect:/organization/dashboard";
    }

    // Voir les dons d'une action
    @GetMapping("/actions/{id}/donations")
    public String viewDonations(@PathVariable Long id, HttpSession session, Model model) {
        User org = (User) session.getAttribute("user");
        if (org == null) {
            return "redirect:/login";
        }

        CharityAction action = charityActionService.findById(id);
        if (action == null || !action.getOrganizationId().equals(org.getId())) {
            return "redirect:/organization/dashboard";
        }

        model.addAttribute("action", action);
        model.addAttribute("donations", donationService.getDonationsByAction(id));
        return "organization/donations";
    }

    // Voir les participants d'une action
    @GetMapping("/actions/{id}/participants")
    public String viewParticipants(@PathVariable Long id, HttpSession session, Model model) {
        User org = (User) session.getAttribute("user");
        if (org == null) {
            return "redirect:/login";
        }

        CharityAction action = charityActionService.findById(id);
        if (action == null || !action.getOrganizationId().equals(org.getId())) {
            return "redirect:/organization/dashboard";
        }

        model.addAttribute("action", action);
        model.addAttribute("participants", participationService.getParticipationsByAction(id));
        return "organization/participants";
    }
}