package be.kdg.integ5.common.events.sharedKernel;

import java.util.UUID;

public record UserGameOwnershipCommand(UUID userId, UUID gameId) {
}
