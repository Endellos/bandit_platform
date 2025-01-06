package be.kdg.integ5.llm.port.out;

import be.kdg.integ5.llm.domain.Request;

public interface AskLlmPort {
    void askLlm(Request message);
}
