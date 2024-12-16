package be.kdg.integ5.lobby.doamin;

import java.util.UUID;

public record MatchingResult(UUID gameId, UUID player1Id, UUID player2Id) {
}
