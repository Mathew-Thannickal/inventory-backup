package com.example.inventory.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/")        // keep this as the only "/"
    public String home(Model model) {
        model.addAttribute("pageTitle", "Home");
        return "index";     // templates/index.html
    }
}