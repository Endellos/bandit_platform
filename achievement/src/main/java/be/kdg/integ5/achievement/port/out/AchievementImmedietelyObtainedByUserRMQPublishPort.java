package be.kdg.integ5.achievement.port.out;

import be.kdg.integ5.common.events.sharedKernel.UserAchievedSomethingEvent;

public interface AchievementImmedietelyObtainedByUserRMQPublishPort {
    void publishUserAchievedSomethingEvent(UserAchievedSomethingEvent event);
}
