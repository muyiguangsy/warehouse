package com.example.warehouse.controller;

import com.example.warehouse.service.GreetingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    private final GreetingService greetingService;

    public HomeController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("message", greetingService.getGreeting());
        return "index";
    }

    @ResponseBody
    @GetMapping("/api/greeting")
    public String greeting() {
        return greetingService.getGreeting();
    }
}
