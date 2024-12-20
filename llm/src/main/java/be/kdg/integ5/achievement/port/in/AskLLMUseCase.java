package be.kdg.integ5.achievement.port.in;

import be.kdg.integ5.common.events.sharedKernel.AskLLMCommand;

public interface AskLLMUseCase {
    void ask(AskLLMCommand command);
}
