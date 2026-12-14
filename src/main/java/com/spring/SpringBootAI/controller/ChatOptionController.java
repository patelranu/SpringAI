package com.spring.SpringBootAI.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat/option")
public class ChatOptionController {
    private final ChatClient chatClient;
    private final double temperature;
    private final int maxTokens;

    public ChatOptionController(
            @Qualifier("ollamaChatClient") ChatClient chatClient,
            @Value("${app.chat.temperature:0.0}") double temperature,
            @Value("${app.chat.max-tokens:10}") int maxTokens) {
        this.chatClient = chatClient;
        this.temperature = temperature;
        this.maxTokens = maxTokens;
    }

    @GetMapping
    public String chatOption(@RequestParam("msg") String message) {
        return chatClient
                .prompt()
                .options(ChatOptions.builder()
                        .temperature(temperature)
                        .maxTokens(maxTokens))
                //.system("You are a helpful assistant.")
                .user(message)
                .call()
                .content();
    }
}
