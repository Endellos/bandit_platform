package be.kdg.integ5.user.port.out;
public interface AchievementCreatePort {
    void createAchievement(String userId, String achievementId, String achievementName, int points, String timestamp);
}
