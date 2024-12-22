package be.kdg.integ5.lobby.util;

import be.kdg.integ5.lobby.adaptor.out.db.entities.GameJpaEntity;
import be.kdg.integ5.lobby.domain.Game;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;


public class GameMapper {

    public static Set<GameJpaEntity> toJpaEntitySet(Set<Game> games) {
        return games.stream()
                .map(game -> {
                    GameJpaEntity jpaEntity = new GameJpaEntity();
                    jpaEntity.setId(game.getId());
                    jpaEntity.setGameName(game.getGameName());
                    jpaEntity.setRoutingKey(game.getRoutingKey());
                    jpaEntity.setUrl(game.getUrl());
                    return jpaEntity;
                })
                .collect(Collectors.toSet());
    }

    public static Set<Game> toDomainSet(Set<GameJpaEntity> gameJpaEntities) {
        return gameJpaEntities.stream()
                .map(jpaEntity -> new Game(
                        jpaEntity.getId(),
                        jpaEntity.getGameName(),
                        jpaEntity.getRoutingKey(),
                        jpaEntity.getUrl()
                ))
                .collect(Collectors.toSet());
    }
}
