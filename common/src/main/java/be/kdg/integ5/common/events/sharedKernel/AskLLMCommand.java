package be.kdg.integ5.common.events.sharedKernel;

import java.util.UUID;

public record AskLLMCommand(
        String message,
        UUID playerId

) {
}
