package com.gangforcode.config;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;

import java.time.Duration;

public class GeminiConfig {

    public static ChatModel createModel() {

        return GoogleAiGeminiChatModel.builder()
            .apiKey(EnvConfig.getGoogleApiKey())
            .modelName("gemini-2.5-flash")
            .temperature(0.7)
            .timeout(Duration.ofSeconds(30))
            .build();
    }
}
