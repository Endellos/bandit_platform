package be.kdg.integ5.achievement.port.out;

import be.kdg.integ5.common.events.sharedKernel.UserAchievedSomethingEvent;

public interface AchievementImmedietelyObtainedByUserPublishPort {
    void publishUserAchievedSomethingEvent(UserAchievedSomethingEvent event);
}
