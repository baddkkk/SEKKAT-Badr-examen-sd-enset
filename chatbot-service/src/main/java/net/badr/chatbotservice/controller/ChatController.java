package net.badr.chatbotservice.controller;

import lombok.RequiredArgsConstructor;
import net.badr.chatbotservice.dto.ChatRequest;
import net.badr.chatbotservice.dto.ChatResponse;
import net.badr.chatbotservice.service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ChatController {

    private final ChatService chatService;

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {
        String response = chatService.chat(request.getMessage());
        return new ChatResponse(response);
    }
}
