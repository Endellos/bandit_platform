package be.kdg.integ5.user.port.out;

import be.kdg.integ5.common.events.sharedKernel.UserRegisteredEvent;

public interface UserRegisteredPublishPort {
    void publishUserRegistered(UserRegisteredEvent event);

}
