package be.kdg.integ5.lobby.adaptor.out.db;

import be.kdg.integ5.lobby.adaptor.out.db.entities.PlayerJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface JpaPlayerRepository extends JpaRepository<PlayerJpaEntity, UUID> {
    boolean existsByIdAndOwnedGames_Id(UUID id, UUID id1);

}
