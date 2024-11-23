package be.kdg.integ5.achievement.adaptor.out.db;

import be.kdg.integ5.achievement.port.in.out.UserGameActivityLoadPort;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class AchievementDBAdaptor implements UserGameActivityLoadPort {

    private final AchievementRepository achievementRepository;
    private final UserAchievementActivityRepository userAchievementActivityRepository;

    public AchievementDBAdaptor(AchievementRepository achievementRepository, UserAchievementActivityRepository userAchievementActivityRepository) {
        this.achievementRepository = achievementRepository;
        this.userAchievementActivityRepository = userAchievementActivityRepository;
    }


    @Override
    public void loadUserGameActivity(UUID userId) {


    }
}
