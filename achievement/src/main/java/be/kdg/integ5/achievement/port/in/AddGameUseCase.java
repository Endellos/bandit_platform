package be.kdg.integ5.achievement.port.in;

import java.util.UUID;

public interface AddGameUseCase {
    void addGame(String gameName, UUID gameId);
}
