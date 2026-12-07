package net.badr.chatbotservice.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("""
                        You are a helpful banking assistant for a French bank application.
                        You can help users with information about their beneficiaries and wire transfers (virements).
                        Always respond in French. Be concise and professional.
                        """)
                .build();
    }

    public String chat(String userMessage) {
        String response = chatClient.prompt()
                .user(userMessage)
                .call()
                .content();
        return response != null ? response : "Je n'ai pas pu generer une reponse. Veuillez reessayer.";
    }
}
