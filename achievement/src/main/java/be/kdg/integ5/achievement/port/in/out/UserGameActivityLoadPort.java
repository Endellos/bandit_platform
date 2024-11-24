package be.kdg.integ5.achievement.port.in.out;

import be.kdg.integ5.achievement.domain.UserGameActivity;

import java.util.List;
import java.util.UUID;

public interface UserGameActivityLoadPort {
    List<UserGameActivity> loadUserGameActivity(UUID userId, UUID gameId);
}
