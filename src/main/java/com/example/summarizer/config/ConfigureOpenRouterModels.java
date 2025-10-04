package com.example.summarizer.config;

import com.embabel.agent.config.models.OpenAiCompatibleModelFactory;
import com.embabel.common.ai.model.Llm;
import com.embabel.common.ai.model.PerTokenPricingModel;
import io.micrometer.observation.ObservationRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class ConfigureOpenRouterModels extends OpenAiCompatibleModelFactory {

    public ConfigureOpenRouterModels(ObservationRegistry observationRegistry) {
        super(
                "https://openrouter.ai",
                "YOUR_OPENROUTER_KEY",
                "/api/v1/chat/completions",
                null,
                observationRegistry
        );
    }


    @Bean
    public Llm deepseek_v3_1_free() {
        return openAiCompatibleLlm(
                "deepseek/deepseek-chat-v3.1:free",
                new PerTokenPricingModel(0.0, 0.0),
                "OpenRouter",
                LocalDate.of(2025, 1, 1)
        );
    }

    @Bean
    public Llm qwen_3_coder() {
        return openAiCompatibleLlm(
                "qwen/qwen3-coder:free",
                new PerTokenPricingModel(0.0, 0.0),
                "OpenRouter",
                LocalDate.of(2025, 1, 1)
        );
    }

    @Bean
    public Llm kimi_k2_07_11free() {
        return openAiCompatibleLlm(
                "moonshotai/kimi-k2:free",
                new PerTokenPricingModel(0.0, 0.0),
                "OpenRouter",
                LocalDate.of(2025, 1, 1)
        );
    }
}