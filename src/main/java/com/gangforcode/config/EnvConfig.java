package com.gangforcode.config;

import io.github.cdimascio.dotenv.Dotenv;

public class EnvConfig {

    private static final Dotenv dotenv = Dotenv.configure()
        .ignoreIfMissing()
        .load();

    public static String getGoogleApiKey() {
        String key = dotenv.get("GOOGLE_API_KEY");

        if (key == null || key.isBlank()) {
            throw new IllegalStateException(
                "GOOGLE_API_KEY is missing in .env file"
            );
        }

        return key;
    }
}
