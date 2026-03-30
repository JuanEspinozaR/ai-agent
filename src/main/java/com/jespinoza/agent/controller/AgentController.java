package com.jespinoza.agent.controller;

import com.jespinoza.agent.model.dto.AgentAdvancedRequest;
import com.jespinoza.agent.model.dto.AgentRequest;
import com.jespinoza.agent.model.dto.AgentResponse;
import com.jespinoza.agent.service.AgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/agent")
public class AgentController {
    @Autowired
    private AgentService agentService;

    @PostMapping("/chat")
    public ResponseEntity<AgentResponse> chat(@RequestBody AgentRequest request) {
        String response = agentService.chat(request.getMessage());
        return ResponseEntity.ok(new AgentResponse(response));
    }

    @PostMapping("/chat/advanced")
    public ResponseEntity<AgentResponse> chatAdvanced(@RequestBody AgentAdvancedRequest request) {
        String response = agentService.chat(
                request.getMessage(),
                request.getTemperature(),
                request.getMaxTokens()
        );
        return ResponseEntity.ok(new AgentResponse(response));
    }

}
