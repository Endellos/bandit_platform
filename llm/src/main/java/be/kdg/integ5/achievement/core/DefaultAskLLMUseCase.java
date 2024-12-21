package be.kdg.integ5.achievement.core;
import be.kdg.integ5.achievement.port.in.AskLLMUseCase;
import be.kdg.integ5.achievement.port.out.RequestCreatePort;
import be.kdg.integ5.achievement.port.out.RequestPublishPort;
import be.kdg.integ5.common.events.sharedKernel.AskLLMCommand;
import org.springframework.stereotype.Service;

@Service
public class DefaultAskLLMUseCase implements AskLLMUseCase {

    private final RequestCreatePort requestCreatePort;
    private final RequestPublishPort requestPublishPort;

    public DefaultAskLLMUseCase(RequestCreatePort requestCreatePort,
                                RequestPublishPort requestPublishPort) {
        this.requestCreatePort = requestCreatePort;
        this.requestPublishPort = requestPublishPort;
    }

    @Override
    public void ask(AskLLMCommand command) {
        requestCreatePort.createRequest(command.question());
        requestPublishPort.publish(command);
    }
}
