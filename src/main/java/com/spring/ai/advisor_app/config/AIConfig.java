package com.spring.ai.advisor_app.config;

import com.spring.ai.advisor_app.advisors.TokenPrintAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AIConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {
        return builder
                .defaultAdvisors(new TokenPrintAdvisor(), new SafeGuardAdvisor(List.of("games"))) //Also implemented SimpleLoggerAdvisor
                .defaultOptions(OllamaChatOptions.builder()
                        .model("codellama:latest")
                        .temperature(0.7)
                        .maxTokens(500)
                        .build())
                .build();
    }
}
