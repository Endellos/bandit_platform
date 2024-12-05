package be.kdg.integ5.user.domain;
import lombok.Data;
import java.util.UUID;
@Data
public class AchievementMinimal {
    private UUID id;
    private String name;
    private String gameName;
    private String description;
    private int points;
    private boolean locked;
}