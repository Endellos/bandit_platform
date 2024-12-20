package be.kdg.integ5.achievement.port.out;

import be.kdg.integ5.common.events.sharedKernel.AskLLMCommand;

public interface RequestPublishPort {
    void publish(AskLLMCommand command);
}
