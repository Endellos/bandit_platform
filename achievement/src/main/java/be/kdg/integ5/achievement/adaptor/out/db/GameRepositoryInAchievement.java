package be.kdg.integ5.achievement.adaptor.out.db;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface GameRepositoryInAchievement extends JpaRepository<JpaGameEntityInAchievement, UUID> {
    Optional<JpaGameEntityInAchievement> findByName(String gameName);
}
