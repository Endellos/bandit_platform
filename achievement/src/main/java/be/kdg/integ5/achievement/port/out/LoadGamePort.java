package be.kdg.integ5.achievement.port.out;
import be.kdg.integ5.achievement.domain.Game;

import java.util.UUID;
public interface LoadGamePort {
    Game loadGame(String gameName);
}
