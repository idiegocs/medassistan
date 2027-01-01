package com.ai.dics.medassistan.config;



import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Configuration
public class AssistConfig {



    @Value("classpath:prompts/system-prompt.st")
    private Resource systemPrompt;

    @Bean("geminiClient")
    ChatClient  geminiChatClient(GoogleGenAiChatModel chatModel) throws IOException {

        return ChatClient.builder(chatModel)
                .defaultSystem(systemPrompt.getContentAsString(StandardCharsets.UTF_8))
                . build();

    }

    @Bean("ollamaClient")
    ChatClient  ollamaChatClient(OllamaChatModel chatModel) throws IOException {

        return ChatClient.builder(chatModel)
                .defaultSystem(systemPrompt.getContentAsString(StandardCharsets.UTF_8))
                .build();

    }
}
