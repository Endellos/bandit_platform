package be.kdg.integ5.achievement.domain;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;
import java.util.UUID;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Achievement {
    private UUID achievementId;
    private UUID gameId;
    private String name;
    private String description;
    private int winsRequired;
    private int roundsRequired;
    private int rewardPoints;
    private String iconUrl;

    public Boolean calculateIfPlayerIsWorthyOfThisAchievementOrNot(List<UserGameActivity> allUserGameActivities) {
        int gamesPlayed = 0;
        int gamesWon = 0;
        boolean isWorthy;

        for (UserGameActivity userGameActivity : allUserGameActivities) {
            if (userGameActivity.gameId().equals(gameId)) {
                gamesPlayed++;
                if (userGameActivity.gameResult().equals(GameResult.WIN)) {
                    gamesWon++;
                }
            }
        }
        isWorthy = gamesPlayed >= roundsRequired && gamesWon >= winsRequired;
        return isWorthy;
    }
}