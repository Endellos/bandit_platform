package be.kdg.integ5.achievement.adaptor.out.db;
import be.kdg.integ5.achievement.domain.Achievement;
import be.kdg.integ5.achievement.domain.UserGameActivity;
import be.kdg.integ5.achievement.port.in.out.AchievementLoadPort;
import be.kdg.integ5.achievement.port.in.out.UserGameActivityLoadPort;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
@Repository
public class AchievementDBAdaptor implements UserGameActivityLoadPort, AchievementLoadPort {

    private final AchievementRepository achievementRepository;
    private final UserAchievementActivityRepository userAchievementActivityRepository;

    public AchievementDBAdaptor(AchievementRepository achievementRepository,
                                UserAchievementActivityRepository userAchievementActivityRepository) {
        this.achievementRepository = achievementRepository;
        this.userAchievementActivityRepository = userAchievementActivityRepository;
    }




    @Override
    public List<Achievement> loadAchievementForGame(UUID gameId) {
        List<JpaAchievementEntity> jpaAchievementEntities = achievementRepository.findByGameId(gameId);
        List<Achievement> achievements = new ArrayList<>();
        for (JpaAchievementEntity ae : jpaAchievementEntities) {
            Achievement achievement = new Achievement();
            achievement.setAchievementId(ae.getId());
            achievement.setGameId(ae.getGameId());
            achievement.setWinsRequired(ae.getWinsRequired());
            achievement.setRoundsRequired(ae.getRoundsRequired());
            achievement.setDescription(ae.getDescription());
            achievement.setName(ae.getName());
            achievement.setIconUrl(ae.getIconUrl());
            achievements.add(achievement);
        }
        return achievements;
    }



    @Override
    public List<UserGameActivity> loadUserGameActivity(UUID userId, UUID gameId) {
        List<JpaUserGameActivityEntity> jpaUserGameActivityEntities = userAchievementActivityRepository.findByUserIdAndGameId(userId, gameId);
        List<UserGameActivity> userGameActivities = new ArrayList<>();
        for (JpaUserGameActivityEntity ugae : jpaUserGameActivityEntities) {
            final UserGameActivity userGameActivity = new UserGameActivity(
                    ugae.getId(),
                    ugae.getUserId(),
                    ugae.getGameId(),
                    ugae.getActivityDate(),
                    ugae.getGameResult(),
                    ugae.getNumberOfMoves(),
                    ugae.getDuration()
            );
            userGameActivities.add(userGameActivity);
        }


        return userGameActivities;
    }
}
