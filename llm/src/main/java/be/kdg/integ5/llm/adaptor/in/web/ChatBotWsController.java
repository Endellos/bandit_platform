package be.kdg.integ5.llm.adaptor.in.web;

import be.kdg.integ5.common.events.sharedKernel.AskLLMCommand;
import be.kdg.integ5.llm.port.in.AskLLMUseCase;

import org.slf4j.Logger;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller

public class ChatBotWsController {
    private final AskLLMUseCase askLLMUseCase;
    private static final Logger log = org.slf4j.LoggerFactory.getLogger(ChatBotWsController.class);

    public ChatBotWsController(AskLLMUseCase askLLMUseCase) {
        this.askLLMUseCase = askLLMUseCase;
    }

    @MessageMapping("/chat")

    public void ask(@Payload AskLLMCommand command) {
        log.info("Received AskLLMCommand: {}", command);
        askLLMUseCase.ask(command);
    }
}
