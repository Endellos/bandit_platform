package be.kdg.integ5.llm.port.in;

import be.kdg.integ5.common.events.sharedKernel.LLMAnsweredEvent;

public interface AnswerLLMUseCase {
    void answer(LLMAnsweredEvent event);

}

