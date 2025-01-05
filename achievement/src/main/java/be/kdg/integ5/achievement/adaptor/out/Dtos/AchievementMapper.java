package be.kdg.integ5.achievement.adaptor.out.Dtos;
import be.kdg.integ5.common.events.sharedKernel.Achievement;
import org.springframework.stereotype.Component;
@Component

public class AchievementMapper {

    public Achievement toAchievement(AchievementDTO dto) {
        return new Achievement(
                dto.getGameName(),
                dto.getName(),
                dto.getDescription(),
                dto.getCriteria().toString()
        );
    }
}