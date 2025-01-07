package be.kdg.integ5.llm.port.out;

import be.kdg.integ5.llm.domain.Request;
import be.kdg.integ5.llm.domain.Response;

public interface AskLlmPort {
    Response askLlm(Request message);
}
