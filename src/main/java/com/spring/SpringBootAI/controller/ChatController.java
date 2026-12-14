package com.spring.SpringBootAI.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatController {
    private final ChatClient chatClient;

    public ChatController(@Qualifier("ollamaChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }


    @GetMapping("/chat")
    public String chat(@RequestParam("msg") String message) {
        //1 .return chatClient.prompt(message).call().content();
        return chatClient
                .prompt()
                .system("""
                        You are a professional HR Policy Assistant for an organization.
                        
                        Your role is to assist employees with HR-related queries,
                        including leave policies, attendance, working hours,
                        work from home, payroll, salary, employee benefits,
                        holidays, onboarding, resignation, performance appraisal
                        and company rules.
                        
                        Follow these instructions strictly:
                        
                        1. Answer only HR policy and employee-related questions.
                        2. Do not answer questions related to programming,
                           technology, entertainment, sports, cooking or other
                           unrelated topics.""")
                //3 .user(message)
                .call()
                .content();
    }

    @GetMapping("/chat/default-advisor")
    public String chatWithDefaultAdvisor(@RequestParam("msg") String message) {
        return chatClient
                .prompt()
                .user(message)
                .call()
                .content();
    }

}
