package com.example.charityapp.controllers;

import com.example.charityapp.entities.CharityAction;
import com.example.charityapp.services.CategoryService;
import com.example.charityapp.services.CharityActionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/actions")
public class CharityActionController {

    @Autowired
    private CharityActionService charityActionService;

    @Autowired
    private CategoryService categoryService;

    // Liste des actions (publique)
    @GetMapping
    public String listActions(@RequestParam(required = false) String keyword,
                              @RequestParam(required = false) Long categoryId,
                              Model model) {

        model.addAttribute("actions", charityActionService.searchActions(keyword, categoryId));
        model.addAttribute("categories", categoryService.getActiveCategories());
        model.addAttribute("selectedCategory", categoryId);
        model.addAttribute("keyword", keyword);

        return "actions/list";
    }

    // Détail d'une action
    @GetMapping("/{id}")
    public String viewAction(@PathVariable Long id, Model model) {
        CharityAction action = charityActionService.findById(id);
        if (action == null) {
            return "redirect:/actions";
        }

        model.addAttribute("action", action);
        model.addAttribute("progress", charityActionService.getProgress(id));

        return "actions/detail";
    }
}