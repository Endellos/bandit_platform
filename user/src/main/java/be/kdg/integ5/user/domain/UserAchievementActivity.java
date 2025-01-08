package be.kdg.integ5.user.domain;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.util.UUID;
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = { "achievementId", "userId", "gameName" })
public class UserAchievementActivity {
    private UUID userId;
    private UUID achievementId;
    private String achievementName;
    private String gameName;
    private LocalDateTime timestamp;
    private boolean isLocked;
}