package be.kdg.integ5.store.commands;

import java.util.UUID;

public record SellGameCommand(
        UUID gameId,
        UUID userId
) {
}
