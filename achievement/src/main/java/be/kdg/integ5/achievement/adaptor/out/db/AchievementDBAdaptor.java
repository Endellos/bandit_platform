package be.kdg.integ5.achievement.adaptor.out.db;
import be.kdg.integ5.achievement.domain.Achievement;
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
            achievement.setCriteria(ae.getCriteria());
            achievement.setDescription(ae.getDescription());
            achievement.setName(ae.getName());
            achievement.setIconUrl(ae.getIconUrl());
            achievements.add(achievement);
        }
        return achievements;
    }



    @Override
    public void loadUserGameActivity(UUID userId, UUID gameId) {


    }
}
