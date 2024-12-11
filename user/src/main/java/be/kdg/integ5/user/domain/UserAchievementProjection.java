package be.kdg.integ5.user.domain;
import lombok.Data;
import java.util.UUID;
@Data
public class UserAchievementProjection {
    private UUID id;
    private String name;
    private String gameName;
    private String description;
    private int points;
    private boolean locked;
}

// the main and complete achievement Achievement is inside the achievement bonded context
// here in the user context there is a small version of it because when we want to retrieve the user achievements for each game lock and unlocked we wont need to call the achievement bounded context everytime
// we can check a list of all achievement for a specific game in this BC
// and we can add unlocked achievements to the locked ones in the user context(they both will show in user profile eventually)