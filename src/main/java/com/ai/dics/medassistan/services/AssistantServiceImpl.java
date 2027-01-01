package com.ai.dics.medassistan.services;

import com.ai.dics.medassistan.dto.ChatRequest;
import jakarta.annotation.PostConstruct;
import lombok.extern.log4j.Log4j2;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.Map;


@Service
@Log4j2
public class AssistantServiceImpl implements AssistantService {


    private final ChatClient geminiChatClient;
    private final ChatClient ollamaChatClient;


    @Value("classpath:prompts/explain-condition.st")
    private Resource explainConditionPrompt;

    @Value("classpath:prompts/symptom-analysis.st")
    private Resource symptomAnalysisPrompt;


    @Value("classpath:prompts/diagnosis-cot.st")
    private Resource diagnosticSymptomPrompt;

    @Value("classpath:prompts/consultation.st")
    private Resource consultPrompt;


    private PromptTemplate explainConditionTemplate;
    private PromptTemplate symptomAnalysisTemplate;
    private PromptTemplate diagnosticSymptomTemplate;
    private PromptTemplate consultTemplate;


    @PostConstruct
    void init()
    {
        explainConditionTemplate=new PromptTemplate(explainConditionPrompt);
        symptomAnalysisTemplate=new PromptTemplate(symptomAnalysisPrompt);
        diagnosticSymptomTemplate=new PromptTemplate(diagnosticSymptomPrompt);
        consultTemplate=new PromptTemplate(consultPrompt);
    }

    public AssistantServiceImpl(@Qualifier("geminiClient") ChatClient geminiChatClient, @Qualifier("ollamaClient")ChatClient ollamaChatClient) {
        this.geminiChatClient = geminiChatClient;
        this.ollamaChatClient = ollamaChatClient;
    }

    @Override
    public String chat(ChatRequest request) {

        log.info("Chat Pregunta: |{}| model {}",request.prompt(),request.model());
        ChatClient chatClient= resolveClient(request.model());
        return chatClient.prompt(request.prompt()).call().content();


    }

    @Override
    public Flux<String> chatStream(ChatRequest request ) {
        log.info("Chat Stream Pregunta: |{}| model {}",request.prompt(),request.model());


        ChatClient chatClient= resolveClient(request.model());

        return chatClient.prompt(request.prompt()).stream().content();
    }

    @Override
    public String explainCondition(String condition, String model) {

        log.info("Explaining condition |{}| {}",condition,model);
        ChatClient chatClient= resolveClient(model);


        String message= explainConditionTemplate.render(Map.of("condicion",condition));

        return chatClient.prompt(message)
                //.user(u -> u.text(template).param("condicion",condition))
                .call().content();
    }

    @Override
    public String analyzeSymptoms(String symptoms, String model) {
        log.info("analyzeSymptoms  symptoms |{}| {}",symptoms,model);
        ChatClient chatClient= resolveClient(model);


        String message= symptomAnalysisTemplate.render(Map.of("sintomas",symptoms));

        return chatClient.prompt(message)
                .call().content();
    }

    @Override
    public String diagnosticSymptoms(String symptoms, String model) {
        log.info("diagnosticSymptoms  symptoms |{}| {}",symptoms,model);
        ChatClient chatClient= resolveClient(model);


        String message= diagnosticSymptomTemplate.render(Map.of("sintomas",symptoms));

        return chatClient.prompt(message)
                .call().content();
    }

    @Override
    public String consult(String query, String model) {
        log.info("consult  query |{}| {}",query,model);
        ChatClient chatClient= resolveClient(model);


        String message= consultTemplate.render(Map.of("consulta",query));

        return chatClient.prompt(message)
                .call().content();
    }


    private ChatClient resolveClient(String model)
    {
        return "ollama".equalsIgnoreCase(model)? ollamaChatClient : geminiChatClient;
    }
}
