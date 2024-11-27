package be.kdg.integ5.common.events.sharedKernel;

import java.util.UUID;

public record GameTerminatedEvent (
        UUID gameId,
        UUID userId,
        UUID sessionId,
        String userPerformance
){}


//so when a game ends.
//an event needs to be published and sent to the event bus
//something like the image above
//
//this would be the user performance string
//game_id UUID
//player_id UUID
//sess_id UUID
//win Bool
//misses int
//hits int
//duration int
//and the rest are just 3 UUID FKs

//