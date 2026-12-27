package com.bankingaiapp.controller;

import com.bankingaiapp.dto.ChatRequest;
import com.bankingaiapp.dto.ChatResponse;
import com.bankingaiapp.tools.BankingTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder, BankingTools bankingTools) {
        this.chatClient = builder
                .defaultSystem("You are a helpful banking assistant. Use the provided tools for account information. "
                        + "Never invent balances or transactions.")
                .defaultTools(bankingTools)
                .build();
    }

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {
        String answer = chatClient.prompt()
                .user(request.message())
                .call()
                .content();
        return new ChatResponse(answer);
    }
}
