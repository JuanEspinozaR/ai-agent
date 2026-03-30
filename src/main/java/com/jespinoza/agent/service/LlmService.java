package com.jespinoza.agent.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.stereotype.Service;

@Service
public class LlmService {
    private final ChatClient chatClient;

    public LlmService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    /**
     * Sends a user message to the LLM and returns the generated text.
     * Uses default model/temperature/max-tokens from application.yml unless overridden.
     */
    public String call(String userMessage) {
        return chatClient.prompt()
                .user(userMessage)
                .call()
                .content();
    }

    /**
     * Same as call(), but with explicit temperature and max tokens.
     * Useful when you want different behavior per endpoint (e.g. strict vs creative).
     */
    public String call(String userMessage, double temperature, int maxTokens) {
        return chatClient.prompt()
                .user(userMessage)
                .options(ChatOptions.builder()
                        .temperature(temperature)
                        .maxTokens(maxTokens)
                        .build())
                .call()
                .content();
    }
}
