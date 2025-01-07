package be.kdg.integ5.llm.core;
import be.kdg.integ5.llm.adaptor.out.web.ExternalApiClient;
import be.kdg.integ5.llm.domain.Request;
import be.kdg.integ5.llm.domain.Response;
import be.kdg.integ5.llm.port.in.AskLLMUseCase;

import be.kdg.integ5.common.events.sharedKernel.AskLLMCommand;
import be.kdg.integ5.llm.port.out.ChatBotPublisher;
import org.springframework.stereotype.Service;

@Service
public class DefaultAskLLMUseCase implements AskLLMUseCase {


    private ExternalApiClient externalApiClient;
    private final ChatBotPublisher chatBotPublisher;

    public DefaultAskLLMUseCase(ExternalApiClient externalApiClient, ChatBotPublisher chatBotPublisher) {
        this.externalApiClient = externalApiClient;
        this.chatBotPublisher = chatBotPublisher;
    }

    @Override
    public String ask(AskLLMCommand command) {

        Response response =externalApiClient.ask(new Request(command.message()));
        chatBotPublisher.publish(response.getResponse(),command.playerId());
        return response.getResponse();

    }
}
