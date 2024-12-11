package be.kdg.integ5.user.port.out;
import be.kdg.integ5.user.domain.UserAchievementProjection;
import java.util.List;
public interface AchievementMinimalLoadPort {
    List<UserAchievementProjection> loadAchievementMinimal(String gameName);
}