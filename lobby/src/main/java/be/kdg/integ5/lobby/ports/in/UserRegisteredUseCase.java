package be.kdg.integ5.lobby.ports.in;

import be.kdg.integ5.common.events.sharedKernel.UserRegisteredEvent;

public interface UserRegisteredUseCase {

    void handleUserRegistered(UserRegisteredEvent event);
}
