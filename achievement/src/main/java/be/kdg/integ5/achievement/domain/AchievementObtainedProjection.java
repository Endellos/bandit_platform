package be.kdg.integ5.achievement.domain;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.UUID;
@AllArgsConstructor
@Data
public class AchievementObtainedProjection {
    private UUID recordId;
    private UUID userId;
    private UUID achievementId;
    private UUID gameId;
}
