package io.github.Maike2961.stock_advisor.config;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.spring.AiService;
import io.github.Maike2961.stock_advisor.assistant.StockAdvisorAssistant;
import io.github.Maike2961.stock_advisor.service.StockInformationService;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@AllArgsConstructor
public class AssistantConfig {

    private final StockInformationService stockInformationService;

    @Bean
    public ChatModel geminiChatLanguageModel(){
        return GoogleAiGeminiChatModel.builder()
                .apiKey(System.getenv("API_KEY"))
                .modelName("gemini-1.5-flash")
                .logRequestsAndResponses(true)
                .build();
    }

    @Bean
    public ChatMemory chatMemory(){
        return MessageWindowChatMemory.withMaxMessages(20);
    }
}
