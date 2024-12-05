package be.kdg.integ5.achievement.port.out;
import be.kdg.integ5.achievement.domain.UserTerminatedGameActivity;
import java.util.List;
import java.util.UUID;

public interface UserFinishedGameActivityLoadPort {
    List<UserTerminatedGameActivity> loadUserGameActivity(UUID userId, UUID gameId);
}
