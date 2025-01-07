package be.kdg.integ5.lobby.domain;

import lombok.NoArgsConstructor;

import java.util.UUID;

@NoArgsConstructor
public class Game {
    private UUID id;

    private String gameName;

    private String routingKey;

    private String url;

    public Game(UUID id, String gameName, String routingKey, String url) {
        this.id = id;
        this.gameName = gameName;
        this.routingKey = routingKey;
        this.url = url;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getRoutingKey() {
        return routingKey;
    }

    public void setRoutingKey(String routingKey) {
        this.routingKey = routingKey;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getGameName() {
        return gameName;
    }

    public void setGameName(String gameName) {
        this.gameName = gameName;
    }
}
