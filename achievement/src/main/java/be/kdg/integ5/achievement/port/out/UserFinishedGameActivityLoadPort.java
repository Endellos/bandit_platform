package be.kdg.integ5.achievement.port.out;
import be.kdg.integ5.achievement.domain.UserGameActivity;
import java.util.List;
import java.util.UUID;

public interface UserFinishedGameActivityLoadPort {
    List<UserGameActivity> loadUserGameActivity(UUID userId, UUID gameId);
}
