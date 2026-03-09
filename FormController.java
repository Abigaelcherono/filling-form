package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FormController {

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("user", new User());
        return "index"; 
    }

    @PostMapping("/submit")
    public String processForm(@ModelAttribute User user, Model model) {
        model.addAttribute("user", user);
        return "success"; 
    }
}