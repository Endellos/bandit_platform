package be.kdg.integ5.achievement.port.out;

import be.kdg.integ5.common.events.sharedKernel.Achievement;

public interface AchievementAddPublishPort {
    void publishUserAchievedSomethingEvent(Achievement achievement);
}
