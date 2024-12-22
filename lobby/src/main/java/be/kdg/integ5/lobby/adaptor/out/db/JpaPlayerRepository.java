package be.kdg.integ5.lobby.adaptor.out.db;

import be.kdg.integ5.lobby.adaptor.out.db.entities.GameJpaEntity;
import be.kdg.integ5.lobby.adaptor.out.db.entities.PlayerJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface JpaPlayerRepository extends JpaRepository<PlayerJpaEntity, UUID> {
    @Transactional
    @Modifying
    @Query("update PlayerJpaEntity p set p.ownedGames = ?1 where p.id = ?2")
    void updateOwnedGamesById(GameJpaEntity ownedGames, UUID id);
    boolean existsByIdAndOwnedGames_Id(UUID id, UUID id1);

    @Query("SELECT p FROM PlayerJpaEntity p WHERE p.id = :playerId")
    Optional<PlayerJpaEntity> findPlayerWithoutGames(@Param("playerId") UUID playerId);

    @Query("SELECT p FROM PlayerJpaEntity p LEFT JOIN FETCH p.ownedGames WHERE p.id = :playerId")
    Optional<PlayerJpaEntity> findPlayerWithGames(@Param("playerId") UUID playerId);







}
