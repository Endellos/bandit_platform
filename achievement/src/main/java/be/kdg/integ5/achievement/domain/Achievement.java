package be.kdg.integ5.achievement.domain;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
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
    private String criteria; // dont change it to enum i'll explain later
    private int rewardPoints;
    private String iconUrl;

    public boolean isCriteriaMet(String progress) {
        return progress != null && progress.equalsIgnoreCase(this.criteria);
    }
}