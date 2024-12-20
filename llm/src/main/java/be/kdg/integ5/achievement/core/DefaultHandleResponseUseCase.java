package be.kdg.integ5.achievement.core;

import be.kdg.integ5.achievement.port.in.HandleResponseUseCase;
import be.kdg.integ5.achievement.port.out.ResponseCretePort;
import be.kdg.integ5.common.events.sharedKernel.LlmResponseReceivedEvent;
import org.springframework.stereotype.Service;

@Service
public class DefaultHandleResponseUseCase implements HandleResponseUseCase {

    private final ResponseCretePort responseCretePort;

    public DefaultHandleResponseUseCase(ResponseCretePort responseCretePort) {
        this.responseCretePort = responseCretePort;
    }

    @Override
    public void handleResponse(LlmResponseReceivedEvent event) {

    }


}
