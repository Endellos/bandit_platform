package be.kdg.integ5.achievement.adaptor.out.db;
import be.kdg.integ5.achievement.port.out.AchievementCreatePort;
import be.kdg.integ5.common.events.sharedKernel.Achievement;
import be.kdg.integ5.achievement.domain.AchievementObtainedProjection;
import be.kdg.integ5.achievement.port.out.AchievementLoadPort;
import be.kdg.integ5.achievement.port.out.AchievementsObtainedProjectionCreatePort;
import be.kdg.integ5.achievement.port.out.AchievementsObtainedProjectionLoadPort;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
@Repository
public class AchievementDBAdaptor implements AchievementsObtainedProjectionCreatePort,
        AchievementsObtainedProjectionLoadPort, AchievementLoadPort, AchievementCreatePort {

    private final AchievementRepository achievementRepository;
    private final UserObtainedProjectedAchievementRepossitory userObtainedProjectedAchievementRepossitory;

    public AchievementDBAdaptor(AchievementRepository achievementRepository,UserObtainedProjectedAchievementRepossitory userObtainedProjectedAchievementRepossitory) {
        this.achievementRepository = achievementRepository;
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
}
















