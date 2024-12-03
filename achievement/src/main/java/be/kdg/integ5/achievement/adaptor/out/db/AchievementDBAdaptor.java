package be.kdg.integ5.achievement.adaptor.out.db;
import be.kdg.integ5.common.events.sharedKernel.Achievement;
import be.kdg.integ5.achievement.domain.AchievementObtainedProjection;
import be.kdg.integ5.achievement.domain.UserTerminatedGameActivity;
import be.kdg.integ5.achievement.port.out.AchievementLoadPort;
import be.kdg.integ5.achievement.port.out.AchievementsObtainedProjectionCreatePort;
import be.kdg.integ5.achievement.port.out.AchievementsObtainedProjectionLoadPort;
import be.kdg.integ5.achievement.port.out.UserFinishedGameActivityLoadPort;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
@Repository
public class AchievementDBAdaptor implements AchievementsObtainedProjectionCreatePort,
        AchievementsObtainedProjectionLoadPort,
        UserFinishedGameActivityLoadPort, AchievementLoadPort {

    private final AchievementRepository achievementRepository;
    private final UserAchievementActivityRepository userAchievementActivityRepository;
    private final UserObtainedProjectedAchievementRepossitory userObtainedProjectedAchievementRepossitory;

    public AchievementDBAdaptor(AchievementRepository achievementRepository,
                                UserAchievementActivityRepository userAchievementActivityRepository, UserObtainedProjectedAchievementRepossitory userObtainedProjectedAchievementRepossitory) {
        this.achievementRepository = achievementRepository;
        this.userAchievementActivityRepository = userAchievementActivityRepository;
        this.userObtainedProjectedAchievementRepossitory = userObtainedProjectedAchievementRepossitory;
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
            achievement.setIconUrl(ae.getIconUrl());
            achievements.add(achievement);
        }
        return achievements;
    }

    @Override
    public List<Achievement> loadAllAchievementsForThisGame(String gameName) {
        List<JpaAchievementEntity> jpaAchievementEntities = achievementRepository.findAllByGameName(gameName);
        List<Achievement> achievements = new ArrayList<>();
        for (JpaAchievementEntity ae : jpaAchievementEntities) {
            Achievement achievement = new Achievement();
            achievement.setAchievementId(ae.getId());
            achievement.setGameId(ae.getGameId());
            achievement.setGameName(ae.getGameName());
            achievement.setCriteria(ae.getCriteria());
            achievement.setDescription(ae.getDescription());
            achievement.setName(ae.getName());
            achievement.setIconUrl(ae.getIconUrl());
            achievements.add(achievement);
        }
        return achievements;
    }


    @Override
    public List<UserTerminatedGameActivity> loadUserGameActivity(UUID userId, UUID gameId) {
        List<JpaUserFinishedGameActivityEntity> jpaUserGameActivityEntities = userAchievementActivityRepository.findByUserIdAndGameId(userId, gameId);
        List<UserTerminatedGameActivity> userGameActivities = new ArrayList<>();
        for (JpaUserFinishedGameActivityEntity ugae : jpaUserGameActivityEntities) {
            final UserTerminatedGameActivity userTerminatedGameActivity = new UserTerminatedGameActivity(
                    ugae.getId(),
                    ugae.getUserId(),
                    ugae.getGameId(),
                    ugae.getActivityDate(),
                    ugae.getGameResult(),
                    ugae.getNumberOfMoves(),
                    ugae.getDuration()
            );
            userGameActivities.add(userTerminatedGameActivity);
        }


        return userGameActivities;
    }

    @Override
    public AchievementObtainedProjection loadAchievementsObtainedProjection(UUID achievementId, UUID gameId, UUID userId) {
        Optional<JpaUserObtainedAchievementsProjectionEntity> jpaUserObtainedAchievementsProjectionEntity =
                userObtainedProjectedAchievementRepossitory.findByAchievementIdAndGameIdAndUserId(achievementId, gameId, userId);
        return jpaUserObtainedAchievementsProjectionEntity.map(userObtainedAchievementsProjectionEntity -> new AchievementObtainedProjection(
                userObtainedAchievementsProjectionEntity.getRecordId(),
                userObtainedAchievementsProjectionEntity.getUserId(),
                userObtainedAchievementsProjectionEntity.getAchievementId(),
                userObtainedAchievementsProjectionEntity.getGameId()
        )).orElse(new AchievementObtainedProjection(null, null, null, null));

    }











    @Override
    public void createAchievementsObtainedProjection(UUID achievementId, UUID gameId, UUID userId) {
        JpaUserObtainedAchievementsProjectionEntity jpaUserObtainedAchievementsProjectionEntity = new JpaUserObtainedAchievementsProjectionEntity();
        jpaUserObtainedAchievementsProjectionEntity.setAchievementId(achievementId);
        jpaUserObtainedAchievementsProjectionEntity.setGameId(gameId);
        jpaUserObtainedAchievementsProjectionEntity.setUserId(userId);
        userObtainedProjectedAchievementRepossitory.save(jpaUserObtainedAchievementsProjectionEntity);

    }
}
















