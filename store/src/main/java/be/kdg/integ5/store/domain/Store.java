package be.kdg.integ5.store.domain;

import be.kdg.integ5.store.commands.SellGameCommand;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor

public class Store {

    List<Game> gameLibrary;

    public void addGame(Game game){
        gameLibrary.add(game);
    }

    public StoreActivity SellGame(SellGameCommand command){
        return new StoreActivity(command.gameId(), command.userId(), LocalDateTime.now());
    }


}