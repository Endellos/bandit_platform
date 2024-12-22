package be.kdg.integ5.lobby.adaptor.out.db;

import be.kdg.integ5.lobby.adaptor.out.db.entities.GameJpaEntity;
import be.kdg.integ5.lobby.domain.Game;
import be.kdg.integ5.lobby.ports.out.GamePort;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class GameDBAdapter implements GamePort {
    private final JpaGameRepository jpaGameRepository;
    private final ObjectMapper objectMapper;


    public GameDBAdapter(JpaGameRepository jpaGameRepository, ObjectMapper objectMapper) {
        this.jpaGameRepository = jpaGameRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public String getGameRoutingKey(UUID gameId) {
        return jpaGameRepository.findById(gameId).orElseThrow().getRoutingKey();
    }

    @Override
    public Optional<Game> getGame(UUID gameId) {
        var gameEntityOptional = jpaGameRepository.findById(gameId);
        return gameEntityOptional.map(gameEntity -> objectMapper.convertValue(gameEntity, Game.class));
    }

    @Override
    public void addGame(Game game) {
        var gameEntity = objectMapper.convertValue(game, GameJpaEntity.class);
        jpaGameRepository.save(gameEntity);
    }

}
