package be.kdg.integ5.store.adaptor.out.db;
import be.kdg.integ5.store.domain.Game;
import be.kdg.integ5.store.domain.Store;

import be.kdg.integ5.store.ports.out.GameCreatePort;
import be.kdg.integ5.store.ports.out.GameLoadPort;
import be.kdg.integ5.store.ports.out.GameRemovePort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
public class StoreDBAdaptor implements GameCreatePort, GameLoadPort, GameRemovePort {

    private final GameRepository gameRepository;

    public StoreDBAdaptor(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public Game saveGame(Game game) {
        return null;
    }

    public Store loadStore() {
        return null;
    }

    public void deleteGame(Game game) {
    }

    @Override
    public void createGame(Game game) {
        JpaGameEntity jpaGameEntity = new JpaGameEntity();
        jpaGameEntity.setId(game.getId());
        jpaGameEntity.setName(game.getName());
        jpaGameEntity.setDescription(game.getDescription());
        jpaGameEntity.setGenre(game.getGenre());
        jpaGameEntity.setPrice(game.getPrice());
        jpaGameEntity.setReleaseDate(game.getReleaseDate());
        jpaGameEntity.setRating(game.getRating());
        jpaGameEntity.setAgeLimit(game.getAgeLimit());
        jpaGameEntity.setUrl(game.getUrl());
        gameRepository.save(jpaGameEntity);

    }


    @Override
    public List<Game> loadGames() {
        List<JpaGameEntity> jpaGameEntities = gameRepository.findAll();
        return jpaGameEntities.stream().map(jpaGameEntity -> new Game(jpaGameEntity.getId(), jpaGameEntity.getName(), jpaGameEntity.getDescription(), jpaGameEntity.getGenre(),
                jpaGameEntity.getPrice(), jpaGameEntity.getReleaseDate(), jpaGameEntity.getRating(), jpaGameEntity.getAgeLimit(), jpaGameEntity.getUrl())).toList();
    }


    @Override
    public Game loadGameByName(String gameName) {
        JpaGameEntity jpaGameEntity = gameRepository.findByName(gameName);
        return new Game(jpaGameEntity.getId(), jpaGameEntity.getName(), jpaGameEntity.getDescription(), jpaGameEntity.getGenre(),
                jpaGameEntity.getPrice(), jpaGameEntity.getReleaseDate(), jpaGameEntity.getRating(), jpaGameEntity.getAgeLimit(), jpaGameEntity.getUrl());
    }


    @Override
    public Game loadGameById(UUID gameId) {
        JpaGameEntity jpaGameEntity = gameRepository.findById(gameId).orElseThrow();
        return new Game(jpaGameEntity.getId(), jpaGameEntity.getName(), jpaGameEntity.getDescription(), jpaGameEntity.getGenre(),
                jpaGameEntity.getPrice(), jpaGameEntity.getReleaseDate(), jpaGameEntity.getRating(), jpaGameEntity.getAgeLimit(), jpaGameEntity.getUrl());
    }


    @Override
    public void removeGame(UUID gameId) {
        gameRepository.deleteById(gameId);
    }
}