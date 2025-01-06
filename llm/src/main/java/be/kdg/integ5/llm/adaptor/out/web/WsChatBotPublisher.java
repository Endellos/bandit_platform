package be.kdg.integ5.llm.adaptor.out.web;

import be.kdg.integ5.llm.port.out.ChatBotPublisher;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class WsChatBotPublisher implements ChatBotPublisher {

    private final SimpMessagingTemplate messagingTemplate;

    public WsChatBotPublisher(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void publish(String message, UUID userId) {
        messagingTemplate.convertAndSend("/user/"+userId+"/chat", message);
    }
}
