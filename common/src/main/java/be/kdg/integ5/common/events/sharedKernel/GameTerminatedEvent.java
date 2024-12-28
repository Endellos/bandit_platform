package be.kdg.integ5.common.events.sharedKernel;

import java.util.UUID;

public record GameTerminatedEvent (
        String gameName,
        UUID userId,
        UUID sessionId,
        String userPerformance
){}

