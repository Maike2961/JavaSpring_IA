package io.github.Maike2961.stock_advisor.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class StockAPIConfig {

    @Value("${stock.api.key}")
    private String apiKey;

    @Bean
    public RestClient getRestClient(){
        return RestClient.builder()
                .baseUrl("https://brapi.dev/api/")
                .build();
    }

    public String getApiKey(){
        return apiKey;
    }
}
