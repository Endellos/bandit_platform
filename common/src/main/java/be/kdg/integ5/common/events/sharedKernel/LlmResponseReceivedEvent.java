package be.kdg.integ5.common.events.sharedKernel;
import java.time.LocalDateTime;

public record LlmResponseReceivedEvent(
        String username,
        String response,
        LocalDateTime responseTime) {}