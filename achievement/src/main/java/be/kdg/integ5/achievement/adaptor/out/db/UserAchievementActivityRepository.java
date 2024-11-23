package be.kdg.integ5.achievement.adaptor.out.db;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserAchievementActivityRepository extends JpaRepository<JpaUserFinishedGameActivityEntity, Long> {
}
