package be.kdg.integ5.user.port.in;

public interface UserAchievedUseCase {
    void userAchieved(String userId, String achievementId, String achievementName, int points, String timestamp);
}
