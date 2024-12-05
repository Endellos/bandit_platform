package be.kdg.integ5.achievement.adaptor.out.db;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AchievementRepository extends JpaRepository<JpaAchievementEntity, UUID> {
    List<JpaAchievementEntity> findByGameId(UUID gameId);
    List<JpaAchievementEntity> findAllByGameName(String gameName);
}
