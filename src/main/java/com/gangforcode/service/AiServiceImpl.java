package com.gangforcode.service;

import com.gangforcode.config.GeminiConfig;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;

public class AiServiceImpl implements AiService {

    private final ChatModel model;

    public AiServiceImpl() {
        this.model = GeminiConfig.createModel();
    }

    @Override
    public String ask(String prompt) {
        var response = model.chat(
            UserMessage.from(prompt)
        );

        return response.aiMessage().text();
    }
}
