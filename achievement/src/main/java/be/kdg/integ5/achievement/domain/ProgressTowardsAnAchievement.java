package be.kdg.integ5.achievement.domain;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.UUID;
@Data
@AllArgsConstructor
public class ProgressTowardsAnAchievement {
    private UUID progressId;
    private UUID playerId;
    private UUID achievementId;
    private UUID gameId;
    private String progressData;
    private boolean completed;

    public void updateProgress(String newProgressData) { // based on the criteria and the data receioved, the progress is updated,
        // for example if the criteria is to win 5 games and the data received is 3, then the progress is updated to 3
        this.progressData = newProgressData;
    }

    public void markAsCompleted() {
        this.completed = true;
    } // this function has the logic of calculating the progress towards the achievement
}
