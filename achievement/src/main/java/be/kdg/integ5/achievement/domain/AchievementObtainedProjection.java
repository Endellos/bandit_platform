package be.kdg.integ5.achievement.domain;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AchievementObtainedProjection {
    // when a user achieve an achievement it the associateion is recorded here in this table so that we dont have to
    // ask the user bounded context all the time for the usr achievements and also we can make sure we dont react if an achievement is obtained twice
    private UUID recordId;
    private UUID userId;
    private UUID achievementId;
    private UUID gameId;
    private String gameName;

    public AchievementObtainedProjection(UUID recordId, UUID userId, UUID achievementId, UUID gameId) {
        this.recordId = recordId;
        this.userId = userId;
        this.achievementId = achievementId;
        this.gameId = gameId;
    }
}
