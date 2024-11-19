package be.kdg.integ5.store.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor

public class Store {

    List<Game> games;

    public void addGame(Game game){
        games.add(game);
    }

    public void removeGame(Game game){
        games.remove(game);
    }

    public void SellGame(Game game){
//        games.remove(game);
    }
}