package be.kdg.integ5.achievement.port.in;

import be.kdg.integ5.common.events.sharedKernel.LlmResponseReceivedEvent;

public interface HandleResponseUseCase {
    void handleResponse(LlmResponseReceivedEvent event);
}

