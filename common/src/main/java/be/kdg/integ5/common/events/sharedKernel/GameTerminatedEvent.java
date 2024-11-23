package be.kdg.integ5.common.events.sharedKernel;

import java.util.UUID;

public record GameTerminatedEvent (
        UUID gameId,
        UUID userId
        // TODO: MONDAY
        // I need to ask margarita and Nico to dicide which information is going to be received using this event from the gaming bounded context
){
}
