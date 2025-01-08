package be.kdg.integ5.llm.port.out;

import java.util.UUID;

public interface ChatBotPublisher {
    void publish(String message, UUID userId);
}
