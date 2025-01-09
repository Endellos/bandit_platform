package be.kdg.integ5.achievement.core;

import be.kdg.integ5.achievement.adaptor.out.Dtos.AchievementDTO;
import be.kdg.integ5.achievement.adaptor.out.Dtos.AchievementMapper;
import be.kdg.integ5.achievement.port.in.AddAchievementCommand;
import be.kdg.integ5.achievement.port.in.AddGameAchievementUseCase;
import be.kdg.integ5.achievement.port.out.AchievementAddPublishPort;
import be.kdg.integ5.achievement.port.out.AchievementCreatePort;
import be.kdg.integ5.achievement.port.out.LoadGamePort;
import be.kdg.integ5.common.events.sharedKernel.Achievement;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
public class DefaultAddGameAchievementUseCase implements AddGameAchievementUseCase {

    private final AchievementCreatePort achievementCreatePort;
    private final AchievementMapper achievementMapper;
    private final ObjectMapper objectMapper;
    private final LoadGamePort loadGamePort;
    private final AchievementAddPublishPort achievementAddPublishPort;

    public DefaultAddGameAchievementUseCase(AchievementCreatePort achievementCreatePort, AchievementMapper achievementMapper, ObjectMapper objectMapper, LoadGamePort loadGamePort, AchievementAddPublishPort achievementAddPublishPort) {
        this.achievementCreatePort = achievementCreatePort;
        this.achievementMapper = achievementMapper;
        this.objectMapper = objectMapper;
        this.loadGamePort = loadGamePort;
        this.achievementAddPublishPort = achievementAddPublishPort;
    }

    @Override
    public void addGameAchievement(AddAchievementCommand command) {
        try {


            for (AchievementDTO dto : command.getAchievements()) {

                UUID gameId = loadGamePort.loadGame(command.getAchievements().get(0).getGameName()).getId();

                String criteriaJson = objectMapper.writeValueAsString(
                        Map.of("criteria", dto.getCriteria())
                );


                Achievement achievement = achievementMapper.toAchievement(dto);
                achievement.setCriteria(criteriaJson);
                achievement.setGameId(gameId);

                achievementCreatePort.createAchievement(achievement);
                achievementAddPublishPort.publishUserAchievedSomethingEvent(achievement);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to process achievement objects", e);
        }
    }


}