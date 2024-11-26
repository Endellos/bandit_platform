package be.kdg.integ5.user.port.in;

import be.kdg.integ5.common.events.sharedKernel.UserAchievedSomethingEvent;

public interface UserAchievedUseCase {
    void userAchieved(UserAchievedSomethingEvent userAchievedSomethingEvent);
}
