package be.kdg.integ5.user.port.in;

import be.kdg.integ5.common.events.sharedKernel.UserBoughtGameEvent;

public interface UserBoughtNewGameUseCase {
    void boughtThisGame(UserBoughtGameEvent event);
}
