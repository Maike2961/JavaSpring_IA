package io.github.Maike2961.stock_advisor.service;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import io.github.Maike2961.stock_advisor.config.StockAPIConfig;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class StockInformationService {

    private final StockAPIConfig stockAPIConfig;
    private final RestClient restClient;


    @Tool("Returs the stock price for the given stock symbols")
    public String getStockPrice(@P("Stock symbols separated by ,")String stockSymbols){
        return fetchData(stockSymbols);
    }

    @Tool("Returs the stock fundaments for the given stock symbols")
    public String getStockFundamental(@P("Stock symbols separated by ,") String stockSymbols){
        return fetchData(stockSymbols + "?fundamental=true");
    }

    @Tool("Returs the stock summary profile for the given stock symbols")
    public String getStockSummaryProfile(@P("Stock separated by ,") String stockSymbols){
        return fetchData(stockSymbols + "?modules=summaryProfile");
    }


    private String fetchData(String url) {
        String delimiter = url.contains("?") ? "&" : "?";
        System.out.println("url: "+ url);
        return restClient.get()
                .uri("quote/"+ url + delimiter + "token=" + stockAPIConfig.getApiKey())
                .retrieve()
                .body(String.class)
                .replaceAll("\\s+", " ").trim();
    }
}
