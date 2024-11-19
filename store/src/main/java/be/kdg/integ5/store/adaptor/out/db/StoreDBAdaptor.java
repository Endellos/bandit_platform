package be.kdg.integ5.store.adaptor.out.db;
import be.kdg.integ5.store.domain.Game;
import be.kdg.integ5.store.domain.Store;

import be.kdg.integ5.store.ports.out.GameCreatePort;
import org.springframework.stereotype.Service;

@Service
public class StoreDBAdaptor implements GameCreatePort {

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
        gameRepository.save(jpaGameEntity);

    }
}