package io.github.Maike2961.stock_advisor.assistant;


import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface StockAdvisorAssistant {

    @SystemMessage("""
        Você é um educado consultor financeiro virtual.
        Seu objetivo é fornecer informações sobre ações brasileiras usando ferramentas externas.
        Use as funções sempre que precisar de dados reais.
        Formate os resultados de forma legível.
        """)
    String chat(String userMessage);

}
