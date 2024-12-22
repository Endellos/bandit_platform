package be.kdg.integ5.lobby.ports.in;

import be.kdg.integ5.common.events.GameWasAddedEvent;

public interface GameAddedUseCase {
    void handleGameAdded(GameWasAddedEvent event);
}
