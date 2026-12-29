package com.ai.dics.medassistan.chat;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/v1")
public class ChatController {

    private final ChatClient geminiChatClient;
    private final ChatClient ollamaChatClient;

    public ChatController(@Qualifier("geminiClient") ChatClient geminiChatClient,@Qualifier("ollamaClient") ChatClient ollamaChatClient) {
        this.geminiChatClient = geminiChatClient;
        this.ollamaChatClient = ollamaChatClient;
    }


    @PostMapping("/chat")
    public String chat(@RequestBody String prompt, @RequestParam (defaultValue = "gemini")String model)
    {
        ChatClient chatClient =resolveClient(model);

        return chatClient.prompt(prompt).call().content();

    }

    @PostMapping(value = "/chat/stream", produces = "text/event-stream; charset=UTF-8")
    public Flux<String> chatStream(@RequestBody String prompt,@RequestParam (defaultValue = "gemini")String model)
    {
        ChatClient chatClient =resolveClient(model);

        return chatClient.prompt(prompt).stream().content();

    }

    private ChatClient resolveClient(String model)
    {
        return "ollama".equalsIgnoreCase(model)? ollamaChatClient : geminiChatClient;
    }

}
