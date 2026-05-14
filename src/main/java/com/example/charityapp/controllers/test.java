package com.example.charityapp.controllers;

import com.example.charityapp.entities.CharityAction;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class test {
    @GetMapping("Article/titre")
    public String liste(Model model)
    {
        model.addAttribute("titre","springboot");
        return "Article";
    }
}