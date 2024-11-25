package be.kdg.integ5.achievement.adaptor.out.db;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;
public interface UserObtainedProjectedAchievementRepossitory extends JpaRepository<JpaUserObtainedAchievementsProjectionEntity, UUID> {
    Optional<JpaUserObtainedAchievementsProjectionEntity> findByAchievementIdAndGameIdAndUserId(UUID achievementId, UUID gameId, UUID userId);
}