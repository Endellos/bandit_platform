package be.kdg.integ5.lobby.doamin;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class Player {
    private UUID id;
    private String username;

//    private Set<Game> ownedGames;
//
//
//    public boolean ownsGame(UUID gameId) {
//
//        return ownedGames.stream()
//                .anyMatch(game -> game.getId().equals(gameId));
//    }

//    public void addGame(Game game) {
//        ownedGames.add(game);
//    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

//    public Set<Game> getOwnedGames() {
//        return ownedGames;
//    }
//
//    public void setOwnedGames(Set<Game> ownedGames) {
//        this.ownedGames = ownedGames;
//    }
}
