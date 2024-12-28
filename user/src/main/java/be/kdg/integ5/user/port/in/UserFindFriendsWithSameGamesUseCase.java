package be.kdg.integ5.user.port.in;

import java.util.Map;
import java.util.UUID;

public interface UserFindFriendsWithSameGamesUseCase {
    Map<UUID, String> findFriendsWithSameGames(UUID userId, UUID gameId);
}