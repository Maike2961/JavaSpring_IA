package io.github.Maike2961.stock_advisor.controller;

import io.github.Maike2961.stock_advisor.assistant.StockAdvisorAssistant;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("chat")
@AllArgsConstructor
public class stockController {

    private final StockAdvisorAssistant assistant;

    @GetMapping
    public Map<String, String> chat(@RequestParam  String userMessage){

        String reply =  assistant.chat(userMessage);
        return Map.of("reply", reply);
    }

}
