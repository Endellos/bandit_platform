package be.kdg.integ5.llm.adaptor.out.web;

import be.kdg.integ5.llm.dto.MessageDTO;
import be.kdg.integ5.llm.port.out.ChatBotPublisher;
import org.slf4j.Logger;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class WsChatBotPublisher implements ChatBotPublisher {

    private final SimpMessagingTemplate messagingTemplate;
    private final Logger log = org.slf4j.LoggerFactory.getLogger(WsChatBotPublisher.class);

    public WsChatBotPublisher(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    public void publish(String message, UUID userId) {
        String url = "/user/"+userId+"/chat";
        log.info("Sending to: "+url);
        MessageDTO messageDTO = new MessageDTO(message);
        messagingTemplate.convertAndSend(url, messageDTO);

    }
}
