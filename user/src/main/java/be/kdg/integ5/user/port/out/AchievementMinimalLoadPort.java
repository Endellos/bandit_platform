package be.kdg.integ5.user.port.out;
import be.kdg.integ5.user.domain.AchievementMinimal;
import java.util.List;
public interface AchievementMinimalLoadPort {
    List<AchievementMinimal> loadAchievementMinimal(String gameName);
}