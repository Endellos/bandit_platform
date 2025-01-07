package be.kdg.integ5.llm.adaptor.out.web;
import be.kdg.integ5.llm.domain.Request;
import be.kdg.integ5.llm.domain.Response;
import be.kdg.integ5.llm.port.out.AskLlmPort;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
public class AskLlmOutAdaptor implements AskLlmPort {

    private final ExternalApiClient externalApiClient;
    private final Logger log = LoggerFactory.getLogger(AskLlmOutAdaptor.class);

    public AskLlmOutAdaptor(ExternalApiClient externalApiClient) {
        this.externalApiClient = externalApiClient;
    }

    /**
     * Calls the external LLM API with Resilience4j Circuit Breaker.
     *
     * @param request The request object to send to the LLM API.
     * @return The response from the LLM API or a fallback response if the circuit breaker is open.
     */
    @CircuitBreaker(name = "llmApiCircuitBreaker", fallbackMethod = "fallbackAsk")
    @Override
    public Response askLlm(Request request) {
        log.info("Calling LLM API with request: {}", request);
        return externalApiClient.ask(request);
    }

    /**
     * Fallback method for the Circuit Breaker.
     *
     * @param request   The original request.
     * @param throwable The exception that triggered the fallback.
     * @return A fallback response.
     */
    public Response fallbackAsk(Request request, Throwable throwable) {
        log.error("LLM API failed. Triggering fallback. Reason: {}", throwable.getMessage());
        return new Response("The chat-bot is unavailable at this time. Please try again later!", Collections.emptyList());
    }


}
