package be.kdg.integ5.achievement.port.in;

import be.kdg.integ5.achievement.adaptor.out.Dtos.AchievementDTO;
import lombok.Data;

import java.util.List;
@Data
public class AddAchievementCommand {

    private List<AchievementDTO> achievements;
}
