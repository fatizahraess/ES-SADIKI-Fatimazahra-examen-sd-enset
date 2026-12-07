package net.essadiki.chatbotservice.controllers;

import lombok.RequiredArgsConstructor;
import net.essadiki.chatbotservice.services.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @GetMapping
    public String ask(@RequestParam String question) {
        return chatService.ask(question);
    }
}