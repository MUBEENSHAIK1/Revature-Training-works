package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class SampleController {

    @GetMapping("/sample")
    public String sample(Model model) {

        model.addAttribute("name", "Testuser");
        model.addAttribute("city", "Coimbature");

        return "sample";
    }
}
