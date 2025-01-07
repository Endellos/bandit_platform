package be.kdg.integ5.llm.core;

import be.kdg.integ5.llm.domain.Request;
import be.kdg.integ5.llm.domain.Response;
import be.kdg.integ5.llm.port.in.AskLLMUseCase;

import be.kdg.integ5.common.events.sharedKernel.AskLLMCommand;
import be.kdg.integ5.llm.port.out.AskLlmPort;
import be.kdg.integ5.llm.port.out.ChatBotPublisher;
import org.springframework.stereotype.Service;

@Service
public class DefaultAskLLMUseCase implements AskLLMUseCase {


    private final AskLlmPort askLlmPort;
    private final ChatBotPublisher chatBotPublisher;

    public DefaultAskLLMUseCase(AskLlmPort askLlmPort, ChatBotPublisher chatBotPublisher) {
        this.askLlmPort = askLlmPort;
        this.chatBotPublisher = chatBotPublisher;
    }


    @Override
    public String ask(AskLLMCommand command) {

        Response response = askLlmPort.askLlm(new Request(command.message()));
        chatBotPublisher.publish(response.getResponse(), command.playerId());
        return response.getResponse();

    }
}
