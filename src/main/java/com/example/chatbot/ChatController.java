package com.example.chatbot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController

public class ChatController {

    @Autowired
    CricketRepository repo;

    @GetMapping("/chat")

    public String getAnswer(@RequestParam String message) {

        CricketData data = repo.findByQuestionContainingIgnoreCase(message.toLowerCase());

        if (data != null) {
            return data.getAnswer();
        }

        return "Sorry I don't know that cricket information.";

    }

}