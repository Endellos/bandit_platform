package be.kdg.integ5.lobby.adaptor.out.db.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "game")
public class GameJpaEntity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    private UUID id;

    private String routingKey;

    private String url;

    private String gameName;
    @ManyToMany(mappedBy = "ownedGames")
    private Set<PlayerJpaEntity> players;

    public GameJpaEntity() {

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

    public Set<PlayerJpaEntity> getPlayers() {
        return players;
    }

    public void setPlayers(Set<PlayerJpaEntity> players) {
        this.players = players;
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

