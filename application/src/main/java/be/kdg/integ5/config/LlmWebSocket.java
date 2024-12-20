package be.kdg.integ5.config;

import be.kdg.integ5.config.handler.LLMHandler;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configurable
@EnableWebSocket
public class LlmWebSocket implements WebSocketConfigurer {


    @Bean
    public LLMHandler llmHandler() {
        return new LLMHandler();
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(llmHandler() ,"/llm/{id}").setAllowedOrigins("*");
    }


}
