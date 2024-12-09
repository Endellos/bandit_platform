package be.kdg.integ5.lobby.doamin;

import java.util.UUID;

public class Game {
    private UUID id;

    private String gameName;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getGameName() {
        return gameName;
    }

    public void setGameName(String gameName) {
        this.gameName = gameName;
    }
}
