package be.kdg.integ5.store.adaptor.out.db;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;
public interface GameRepository extends JpaRepository<JpaGameEntity, UUID> {

    JpaGameEntity findByNameIgnoreCase(String gameId);

}