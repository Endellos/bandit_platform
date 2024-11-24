package be.kdg.integ5.achievement.adaptor.out.db;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface UserAchievementActivityRepository extends JpaRepository<JpaUserGameActivityEntity, Long> {

    List<JpaUserGameActivityEntity> findByUserIdAndGameId(UUID userId, UUID gameId);
}
