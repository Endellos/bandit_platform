package be.kdg.integ5.achievement.adaptor.out.db;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface AchievementRepository extends JpaRepository<JpaAchievementEntity, UUID> {
}
