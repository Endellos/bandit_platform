package be.kdg.integ5.user.adaptor.db;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AchievementActivityRepository extends JpaRepository<JpaAchievementActivityEntity, Long> {
    List<JpaAchievementActivityEntity> findAllByUserId(UUID userId);
}
