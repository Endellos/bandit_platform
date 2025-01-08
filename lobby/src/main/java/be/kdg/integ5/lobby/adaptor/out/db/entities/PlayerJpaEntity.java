package be.kdg.integ5.lobby.adaptor.out.db.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.sql.Types;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "player")
public class PlayerJpaEntity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    UUID id;
    String username;

    @ManyToMany
    @JoinTable(
            name = "player_game",
            joinColumns = @JoinColumn(name = "player_id"),
            inverseJoinColumns = @JoinColumn(name = "game_id")
    )
    @JsonIgnore
//    @OnDelete(action = OnDeleteAction.SET_DEFAULT)
    Set<GameJpaEntity> ownedGames;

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

    public Set<GameJpaEntity> getOwnedGames() {
        return ownedGames;
    }

    public void setOwnedGames(Set<GameJpaEntity> ownedGames) {
        this.ownedGames = ownedGames;
    }
}
