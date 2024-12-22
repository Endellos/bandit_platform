package be.kdg.integ5.lobby.ports.in;

import be.kdg.integ5.common.events.sharedKernel.UserBoughtGameEvent;

public interface GameBoughtUseCase {
    void handleGameBought(UserBoughtGameEvent event);
}
