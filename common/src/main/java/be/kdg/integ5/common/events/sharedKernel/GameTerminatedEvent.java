package be.kdg.integ5.common.events.sharedKernel;

import java.util.UUID;

public record GameTerminatedEvent (
        UUID gameId,
        UUID userId,
        UUID sessionId,
        String userPerformance
){}

