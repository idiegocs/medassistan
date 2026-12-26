package com.ai.dics.medassistan;

import lombok.extern.log4j.Log4j2;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
@Log4j2
public class TestLLMcall implements CommandLineRunner {

    private final ChatModel chatModel;

    public TestLLMcall(ChatModel chatModel, ChatModel chatModel1) {
        this.chatModel = chatModel1;
    }

    @Override
    public void run(String... args) throws Exception {

        String pregunta="Que es la fiebre?";
        log.info("Pregunta Model: "+pregunta);

        ChatResponse chatResponse=chatModel.call(new Prompt(pregunta));
        String content= Objects.requireNonNull(chatResponse.getResult()).getOutput().getText();

        log.info("Respuesta LLM\n------------------\n{}", content);

        log.info("=============METADATA==============");
        log.info("Model: "+chatResponse.getMetadata().getModel());
        log.info("Token Entrada: "+chatResponse.getMetadata().getUsage().getPromptTokens());
        log.info("Token Salida: "+chatResponse.getMetadata().getUsage().getCompletionTokens());
        log.info("Finish Reason: "+chatResponse.getResult().getMetadata().getFinishReason());

    }
}
