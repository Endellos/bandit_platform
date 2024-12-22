package be.kdg.integ5.lobby.adaptor.out.db;

import be.kdg.integ5.lobby.adaptor.out.db.entities.GameJpaEntity;
import be.kdg.integ5.lobby.adaptor.out.db.entities.PlayerJpaEntity;
import be.kdg.integ5.lobby.domain.Game;
import be.kdg.integ5.lobby.domain.Player;
import be.kdg.integ5.lobby.ports.out.PlayerDataPort;
import be.kdg.integ5.lobby.util.GameMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Component
public class PlayerDataDBAdapter implements PlayerDataPort {

    private final JpaPlayerRepository jpaPlayerRepository;
    public ObjectMapper objectMapper;


    public PlayerDataDBAdapter(JpaPlayerRepository jpaPlayerRepository, ObjectMapper objectMapper) {
        this.jpaPlayerRepository = jpaPlayerRepository;
        this.objectMapper = objectMapper;

    }

    @Override
    public boolean isPlayerOwnerOfGame(UUID playerId, UUID gameId) {

        return jpaPlayerRepository.existsByIdAndOwnedGames_Id(playerId, gameId);
    }

    @Override
    public String getUsername(UUID playerId) {
        return jpaPlayerRepository.findById(playerId).get().getUsername();
    }

    @Override
    public Optional<Player> getPlayerWithOutGames(UUID playerId) {
        var playerEntityOptional = jpaPlayerRepository.findPlayerWithoutGames(playerId);
        return playerEntityOptional.map(playerEntity -> objectMapper.convertValue(playerEntity, Player.class));
    }

    @Override
    public Optional<Player> getPlayerWithGames(UUID playerId) {
        var playerEntityOptional = jpaPlayerRepository.findPlayerWithGames(playerId);
        var gameJpaEntities = playerEntityOptional.get().getOwnedGames();
        Set<Game> games = GameMapper.toDomainSet(gameJpaEntities);
        var playerOptional = playerEntityOptional.map(playerEntity -> objectMapper.convertValue(playerEntity, Player.class));
        playerOptional.get().setOwnedGames(games);
        return playerOptional;
    }

    @Override
    public void savePlayer(Player player) {
        PlayerJpaEntity playerEntity = new PlayerJpaEntity();
        playerEntity.setId(player.getId());
        playerEntity.setUsername(player.getUsername());

        Set<GameJpaEntity> gameJpaEntities = GameMapper.toJpaEntitySet(player.getOwnedGames());
        playerEntity.setOwnedGames(gameJpaEntities);

        jpaPlayerRepository.save(playerEntity);
    }


}
