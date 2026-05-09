package com.example.ktra08.controller;

import com.example.ktra08.service.AiService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/ai")
public class AiController {
    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @GetMapping
    public String aiPage() {
        return "ai";
    }

    @PostMapping
    public String ask(@RequestParam String question, Model model) {
        model.addAttribute("question", question);
        model.addAttribute("answer", aiService.ask(question));
        return "ai";
    }
}
