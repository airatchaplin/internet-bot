package com.internetbot.controller;

import com.internetbot.model.QuestionAnswer;
import com.internetbot.service.InternetSupportService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class InternetBotController {

    private final InternetSupportService supportService;

    public InternetBotController(InternetSupportService supportService) {
        this.supportService = supportService;
    }

    @GetMapping("/")
    public String index(Model model) {
        List<QuestionAnswer> history = supportService.getHistory();
        model.addAttribute("history", history);
        return "index";
    }

    @PostMapping("/ask")
    public String ask(@RequestParam String question, Model model) {
        supportService.processQuestion(question);
        List<QuestionAnswer> history = supportService.getHistory();
        model.addAttribute("history", history);
        model.addAttribute("lastQuestion", question);
        return "index";
    }

    @PostMapping("/clear")
    public String clear() {
        supportService.clearHistory();
        return "redirect:/";
    }
}
