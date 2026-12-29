package com.ai.dics.medassistan.runners;


import lombok.extern.log4j.Log4j2;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;


//@Component
@Log4j2
public class ChatClientConsumer implements CommandLineRunner {

    private final ChatClient chatClient;

    public ChatClientConsumer(ChatClient chatClient) {
        this.chatClient = chatClient;
    }


    @Override
    public void run(String... args) throws Exception {


        String response= chatClient.prompt("Que es la fiebre?")
                .call()
                .content();

        log.info("Response: {}", response);



    }
}