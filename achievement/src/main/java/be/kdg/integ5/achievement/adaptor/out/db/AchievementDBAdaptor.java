package be.kdg.integ5.achievement.adaptor.out.db;
import be.kdg.integ5.achievement.domain.Game;
import be.kdg.integ5.achievement.port.out.*;
import be.kdg.integ5.common.events.sharedKernel.Achievement;
import be.kdg.integ5.achievement.domain.AchievementObtainedProjection;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
@Slf4j
@Repository
public class AchievementDBAdaptor implements AchievementsObtainedProjectionCreatePort,
        AchievementsObtainedProjectionLoadPort, AchievementLoadPort, AchievementCreatePort,
        CreateGamePort, LoadGamePort {

    private final AchievementRepository achievementRepository;
    private final UserObtainedProjectedAchievementRepossitory userObtainedProjectedAchievementRepossitory;
    private final GameRepositoryInAchievement gameRepositoryInAchievement;

    public AchievementDBAdaptor(AchievementRepository achievementRepository,
                                UserObtainedProjectedAchievementRepossitory userObtainedProjectedAchievementRepossitory, GameRepositoryInAchievement gameRepositoryInAchievement) {
        this.achievementRepository = achievementRepository;
        this.userObtainedProjectedAchievementRepossitory = userObtainedProjectedAchievementRepossitory;
        this.gameRepositoryInAchievement = gameRepositoryInAchievement;
    }


    @Override
    public List<Achievement> loadAchievementForGame(UUID gameId) {
        List<JpaAchievementEntity> jpaAchievementEntities = achievementRepository.findByGameId(gameId);
        List<Achievement> achievements = new ArrayList<>();
        for (JpaAchievementEntity ae : jpaAchievementEntities) {
            Achievement achievement = new Achievement();
            achievement.setAchievementId(ae.getId());
            achievement.setGameId(ae.getGameId());
            achievement.setGameName(ae.getGameName());
            achievement.setCriteria(ae.getCriteria());
            achievement.setDescription(ae.getDescription());
            achievement.setName(ae.getName());
            achievements.add(achievement);
        }
        return achievements;
    }

    @Override
    public List<Achievement> loadAchievementForGame(String name) {
        List<JpaAchievementEntity> jpaAchievementEntities = achievementRepository.findAllByGameName(name);
        List<Achievement> achievements = new ArrayList<>();
        for (JpaAchievementEntity ae : jpaAchievementEntities) {
            Achievement achievement = new Achievement();
            achievement.setAchievementId(ae.getId());
            achievement.setGameId(ae.getGameId());
            achievement.setGameName(ae.getGameName());
            achievement.setCriteria(ae.getCriteria());
            achievement.setDescription(ae.getDescription());
            achievement.setName(ae.getName());
            achievements.add(achievement);
        }
        return achievements;
    }


    @Override
    public AchievementObtainedProjection loadAchievementsObtainedProjection(UUID achievementId,  UUID userId) {
        Optional<JpaUserObtainedAchievementsProjectionEntity> jpaUserObtainedAchievementsProjectionEntity =
                userObtainedProjectedAchievementRepossitory.findByAchievementIdAndUserId(achievementId, userId);
        log.info("AchievementObtainedProjection: " + jpaUserObtainedAchievementsProjectionEntity);
        return jpaUserObtainedAchievementsProjectionEntity.map(userObtainedAchievementsProjectionEntity -> new AchievementObtainedProjection(
                userObtainedAchievementsProjectionEntity.getRecordId(),
                userObtainedAchievementsProjectionEntity.getUserId(),
                userObtainedAchievementsProjectionEntity.getAchievementId(),
                userObtainedAchievementsProjectionEntity.getGameId(),
                userObtainedAchievementsProjectionEntity.getGameName()
        )).orElse(new AchievementObtainedProjection(null, null, null, null, null));

    }

    @Override
    public List<AchievementObtainedProjection> loadAllAchievementsObtainedProjection(UUID userId, String gameName, UUID achievementId) {
        List<JpaUserObtainedAchievementsProjectionEntity> jpaUserObtainedAchievementsProjectionEntities =
                userObtainedProjectedAchievementRepossitory.findAllByAchievementIdAndGameNameAndUserId(achievementId, gameName, userId);
        List<AchievementObtainedProjection> achievementObtainedProjections = new ArrayList<>();
        for (JpaUserObtainedAchievementsProjectionEntity jpaUserObtainedAchievementsProjectionEntity : jpaUserObtainedAchievementsProjectionEntities) {
            AchievementObtainedProjection achievementObtainedProjection = new AchievementObtainedProjection();
            achievementObtainedProjection.setRecordId(jpaUserObtainedAchievementsProjectionEntity.getRecordId());
            achievementObtainedProjection.setUserId(jpaUserObtainedAchievementsProjectionEntity.getUserId());
            achievementObtainedProjection.setAchievementId(jpaUserObtainedAchievementsProjectionEntity.getAchievementId());
            achievementObtainedProjection.setGameId(jpaUserObtainedAchievementsProjectionEntity.getGameId());
            achievementObtainedProjections.add(achievementObtainedProjection);
        }
        return achievementObtainedProjections;
    }


    @Override
    public void createAchievementsObtainedProjection(UUID achievementId, UUID gameId, UUID userId, String gameName) {
        // log the class the function and the parameters
        log.info("Class: " + this.getClass().getName());
        log.info("Function: " + Thread.currentThread().getStackTrace()[1].getMethodName());
        log.info("AchievementId: " + achievementId);
        log.info("GameId: " + gameId);
        log.info("UserId: " + userId);
        log.info("GameName: " + gameName);

        JpaUserObtainedAchievementsProjectionEntity jpaUserObtainedAchievementsProjectionEntity = new JpaUserObtainedAchievementsProjectionEntity();
        jpaUserObtainedAchievementsProjectionEntity.setAchievementId(achievementId);
        jpaUserObtainedAchievementsProjectionEntity.setGameId(gameId);
        jpaUserObtainedAchievementsProjectionEntity.setUserId(userId);
        jpaUserObtainedAchievementsProjectionEntity.setGameName(gameName);
        userObtainedProjectedAchievementRepossitory.save(jpaUserObtainedAchievementsProjectionEntity);

    }



    @Override
    public void createAchievement(Achievement achievement) {
        JpaAchievementEntity jpaAchievementEntity = new JpaAchievementEntity();
        jpaAchievementEntity.setGameId(achievement.getGameId());
        jpaAchievementEntity.setGameName(achievement.getGameName());
        jpaAchievementEntity.setCriteria(achievement.getCriteria());
        jpaAchievementEntity.setDescription(achievement.getDescription());
        jpaAchievementEntity.setName(achievement.getName());
        achievementRepository.save(jpaAchievementEntity);
    }



    @Override
    public void createGame(String name, UUID id) {
        JpaGameEntityInAchievement jpaGameEntityInAchievement = new JpaGameEntityInAchievement();
        jpaGameEntityInAchievement.setName(name);
        jpaGameEntityInAchievement.setId(id);
        gameRepositoryInAchievement.save(jpaGameEntityInAchievement);
    }


    @Override
    public Game loadGame(String gameName) {
        Game game = new Game();
        Optional<JpaGameEntityInAchievement> jpaGameEntityInAchievement = gameRepositoryInAchievement.findByName(gameName);
        if (jpaGameEntityInAchievement.isPresent()) {
            game.setId(jpaGameEntityInAchievement.get().getId());
            game.setName(jpaGameEntityInAchievement.get().getName());
        }
        return game;
    }
}
















