package be.kdg.integ5.achievement.domain;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.UUID;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PlayerObtainedAchievement {


    private UUID playerAchievementId;
    private UUID playerId;
    private UUID achievementId;
    private Boolean isUnlocked;
    private LocalDateTime unlockedAt;

}