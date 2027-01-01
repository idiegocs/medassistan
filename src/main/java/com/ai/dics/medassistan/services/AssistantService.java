package com.ai.dics.medassistan.services;


import com.ai.dics.medassistan.dto.ChatRequest;
import reactor.core.publisher.Flux;



public interface AssistantService {

    String chat(ChatRequest request);
    Flux<String> chatStream(ChatRequest  request);
    String explainCondition(String condition, String model);
    String analyzeSymptoms(String symptoms, String model);
    String diagnosticSymptoms(String symptoms, String model);
    String consult(String query, String model);
}