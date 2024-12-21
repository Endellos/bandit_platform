package be.kdg.integ5.achievement.port.in;

import be.kdg.integ5.common.events.sharedKernel.LLMAnsweredEvent;

public interface AnswerLLMUseCase {
    void answer(LLMAnsweredEvent event);

}

