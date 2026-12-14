package com.spring.SpringBootAI.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.api.MemoryAdvisor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat/memory")
@SuppressWarnings("removal")
/**
 * chatmemorry(I)>messageChatMemoryAdvisor(Impl)
 * chatmemoryrepository(I)>InMemoryChatMemoryRepository(Impl)
 */
public class ChatMemoryController {
    private final ChatClient chatClient;

    public ChatMemoryController(@Qualifier("chatMemoryChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping
    public String chatWithMemory(
            @RequestParam("msg") String message,
            @RequestParam("conversationId") String conversationId) {
        return chatClient
                .prompt()
                .advisors(advisors -> advisors.param(MemoryAdvisor.CONVERSATION_ID, conversationId))
                .user(message)
                .call()
                .content();
    }
}
