package com.example.controllers;

import com.example.agents.ImmobilierAiAgent;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class AiAgentController {

    private final ImmobilierAiAgent aiAgent;

    @GetMapping(value = "/chat", produces = "text/markdown")
    public String chat(@RequestParam("message") String message) {
        return aiAgent.chat(message);
    }
}