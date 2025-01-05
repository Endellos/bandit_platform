package be.kdg.integ5.achievement.port.out;

import be.kdg.integ5.common.events.sharedKernel.Achievement;

public interface AchievementCreatePort {
    void createAchievement(Achievement achievement);
}
