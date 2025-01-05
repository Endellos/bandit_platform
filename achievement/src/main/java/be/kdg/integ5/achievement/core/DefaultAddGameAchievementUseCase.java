package be.kdg.integ5.achievement.core;

import be.kdg.integ5.achievement.adaptor.out.Dtos.AchievementDTO;
import be.kdg.integ5.achievement.adaptor.out.Dtos.AchievementMapper;
import be.kdg.integ5.achievement.port.in.AddAchievementCommand;
import be.kdg.integ5.achievement.port.in.AddGameAchievementUseCase;
import be.kdg.integ5.achievement.port.out.AchievementCreatePort;
import be.kdg.integ5.common.events.sharedKernel.Achievement;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class DefaultAddGameAchievementUseCase implements AddGameAchievementUseCase {

    private final AchievementCreatePort achievementCreatePort;
    private final AchievementMapper achievementMapper;
    private final ObjectMapper objectMapper;

    public DefaultAddGameAchievementUseCase(
            AchievementCreatePort achievementCreatePort,
            AchievementMapper achievementMapper,
            ObjectMapper objectMapper) {
        this.achievementCreatePort = achievementCreatePort;
        this.achievementMapper = achievementMapper;
        this.objectMapper = objectMapper;
    }

    @Override
    public void addGameAchievement(AddAchievementCommand command) {
        try {


            for (AchievementDTO dto : command.getAchievements()) {


                String criteriaJson = objectMapper.writeValueAsString(
                        Map.of("criteria", dto.getCriteria())
                );


                Achievement achievement = achievementMapper.toAchievement(dto);
                achievement.setCriteria(criteriaJson);


                achievementCreatePort.createAchievement(achievement);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to process achievement objects", e);
        }
    }


}