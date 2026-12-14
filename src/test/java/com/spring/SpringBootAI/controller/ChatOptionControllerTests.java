package com.spring.SpringBootAI.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ChatOptionControllerTests {
    private final ChatClient chatClient = mock(ChatClient.class);
    private final ChatClient.ChatClientRequestSpec prompt = mock(ChatClient.ChatClientRequestSpec.class);
    private final ChatClient.CallResponseSpec response = mock(ChatClient.CallResponseSpec.class);
    private final ChatOptionController controller = new ChatOptionController(chatClient, 0.4, 256);

    @BeforeEach
    void setUp() {
        when(chatClient.prompt()).thenReturn(prompt);
        when(prompt.options(org.mockito.ArgumentMatchers.<ChatOptions.Builder<?>>any())).thenReturn(prompt);
        when(prompt.user(anyString())).thenReturn(prompt);
        when(prompt.call()).thenReturn(response);
        when(response.content()).thenReturn("Generated response");
    }

    @Test
    void chatOptionUsesConfiguredOptionsAndReturnsResponse() {
        String result = controller.chatOption("Explain Spring AI");

        assertEquals("Generated response", result);
        verify(prompt).user("Explain Spring AI");
        verify(prompt).options(argThat((ChatOptions.Builder<?> builder) -> {
            ChatOptions options = builder.build();
            return options.getTemperature().equals(0.4) && options.getMaxTokens().equals(256);
        }));
    }
}
