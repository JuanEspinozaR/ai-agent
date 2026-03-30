package com.jespinoza.agent.service;

import org.springframework.stereotype.Service;


@Service
public class AgentService {
    private final LlmService llmService;

    public AgentService(LlmService llmService) {
        this.llmService = llmService;
    }

    /**
     * Single entry point for the agent: prompt in, response out.
     * Uses default LLM settings from application.yml.
     */
    public String chat(String userPrompt) {
        if (userPrompt == null || userPrompt.isBlank()) {
            return "Please send a non-empty message.";
        }
        return llmService.call(userPrompt.trim());
    }

    /**
     * Same as chat() but with explicit temperature and max tokens.
     * Example: strict answers (low temp) vs brainstorming (higher temp).
     */
    public String chat(String userPrompt, double temperature, int maxTokens) {
        if (userPrompt == null || userPrompt.isBlank()) {
            return "Please send a non-empty message.";
        }
        return llmService.call(userPrompt.trim(), temperature, maxTokens);
    }
}
