package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {

    // Show the about page
    @GetMapping("/about")
    public String aboutPage() {
        return "about";
    }
}

