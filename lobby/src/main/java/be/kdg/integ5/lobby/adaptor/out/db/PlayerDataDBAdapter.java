package be.kdg.integ5.lobby.adaptor.out.db;

import be.kdg.integ5.lobby.doamin.Player;
import be.kdg.integ5.lobby.ports.out.PlayerDataPort;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.util.Optional;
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
    public Optional<Player> getPlayer(UUID playerId) {
        var playerEntityOptional = jpaPlayerRepository.findPlayerWithoutGames(playerId);
        return playerEntityOptional.map(playerEntity -> objectMapper.convertValue(playerEntity, Player.class));
    }


}
