package be.kdg.integ5.llm.port.in;
import be.kdg.integ5.common.events.sharedKernel.AskLLMCommand;
import be.kdg.integ5.llm.domain.Response;

import java.util.concurrent.CompletableFuture;

public interface AskLLMUseCase {
   String ask(AskLLMCommand command);
}
