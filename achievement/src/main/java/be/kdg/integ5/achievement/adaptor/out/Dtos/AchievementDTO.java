package be.kdg.integ5.achievement.adaptor.out.Dtos;
import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class AchievementDTO {
    private String gameName;
    private String name;
    private String description;
    private List<Map<String, Object>> criteria;
    private int achievementPoints;
}
