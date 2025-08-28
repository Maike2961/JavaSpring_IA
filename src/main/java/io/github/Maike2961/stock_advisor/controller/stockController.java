package io.github.Maike2961.stock_advisor.controller;

import io.github.Maike2961.stock_advisor.assistant.StockAdvisorAssistant;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("chat")
@AllArgsConstructor
public class stockController {

    private final StockAdvisorAssistant assistant;

    @GetMapping
    public String chat(@RequestParam  String userMessage){
        return assistant.chat(userMessage);
    }

}
