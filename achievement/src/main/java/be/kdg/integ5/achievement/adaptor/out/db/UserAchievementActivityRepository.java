package be.kdg.integ5.achievement.adaptor.out.db;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface UserAchievementActivityRepository extends JpaRepository<JpaUserFinishedGameActivityEntity, Long> {

    List<JpaUserFinishedGameActivityEntity> findByUserIdAndGameId(UUID userId, UUID gameId);
}
