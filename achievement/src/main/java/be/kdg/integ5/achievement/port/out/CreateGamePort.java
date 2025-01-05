package be.kdg.integ5.achievement.port.out;
import java.util.UUID;

public interface CreateGamePort {
    void createGame(String name, UUID id);
}
