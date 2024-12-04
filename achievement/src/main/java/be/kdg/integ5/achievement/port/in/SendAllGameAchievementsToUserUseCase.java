package be.kdg.integ5.achievement.port.in;
import java.util.List;

public interface SendAllGameAchievementsToUserUseCase {
    void sendAllGameAchievementsToUserForEachGame(List<String> games);
}