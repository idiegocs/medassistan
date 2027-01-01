package com.ai.dics.medassistan.controller;

import com.ai.dics.medassistan.dto.ChatRequest;
import com.ai.dics.medassistan.services.AssistantService;
import jakarta.validation.Valid;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/v1")
public class ChatController {


    private final AssistantService assistantService;

    public ChatController(AssistantService assistantService) {
        this.assistantService = assistantService;
    }

    @PostMapping("/chat")
    @ResponseBody
    public ResponseEntity<String> chat(@RequestBody ChatRequest chatRequest)
    {

        String response=assistantService.chat(chatRequest);

        return ResponseEntity.ok(response);

    }

    @PostMapping(value = "/chat/stream", produces = "text/event-stream; charset=UTF-8")
    public Flux<String> chatStream(@RequestBody ChatRequest chatRequest)
    {


        return assistantService.chatStream(chatRequest);

    }

    @PostMapping(value = "/chat/explain")
    public ResponseEntity<String> explainCondition(@Valid @RequestBody ChatRequest chatRequest)
    {


        return ResponseEntity.ok(assistantService.explainCondition(chatRequest.prompt(),chatRequest.model()));

    }


    @PostMapping(value = "/chat/symptom")
    public ResponseEntity<String> symptomAnalisis(@Valid @RequestBody ChatRequest chatRequest)
    {


        return ResponseEntity.ok(assistantService.analyzeSymptoms(chatRequest.prompt(),chatRequest.model()));

    }

    @PostMapping(value = "/chat/diagnostic")
    public ResponseEntity<String> diagnosticAnalisis(@Valid @RequestBody ChatRequest chatRequest)
    {


        return ResponseEntity.ok(assistantService.diagnosticSymptoms(chatRequest.prompt(),chatRequest.model()));

    }

    @PostMapping(value = "/chat/consult")
    public ResponseEntity<String> consultAnalisis(@Valid @RequestBody ChatRequest chatRequest)
    {


        return ResponseEntity.ok(assistantService.consult(chatRequest.prompt(),chatRequest.model()));

    }



}
