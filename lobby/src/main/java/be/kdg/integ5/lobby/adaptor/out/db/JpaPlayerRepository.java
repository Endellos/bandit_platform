package be.kdg.integ5.lobby.adaptor.out.db;

import be.kdg.integ5.lobby.adaptor.out.db.entities.PlayerJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface JpaPlayerRepository extends JpaRepository<PlayerJpaEntity, UUID> {
    boolean existsByIdAndOwnedGames_Id(UUID id, UUID id1);

    @Query("SELECT p FROM PlayerJpaEntity p WHERE p.id = :playerId")
    Optional<PlayerJpaEntity> findPlayerWithoutGames(@Param("playerId") UUID playerId);


}
