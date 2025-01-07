package be.kdg.integ5.user.core;

import be.kdg.integ5.user.domain.UserAchievementProjection;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.domain.UserAchievementActivity;
import be.kdg.integ5.user.domain.UserShoppingActivity;
import be.kdg.integ5.user.port.in.UserProfileUseCase;
import be.kdg.integ5.user.port.out.AchievementMinimalLoadPort;
import be.kdg.integ5.user.port.out.UserLoadPort;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.*;
@Slf4j
@Service
public class DefaultUserProfileUseCase implements UserProfileUseCase {

    private final UserLoadPort userLoadPort;
    private final AchievementMinimalLoadPort achievementMinimalLoadPort;

    public DefaultUserProfileUseCase(UserLoadPort userLoadPort, AchievementMinimalLoadPort achievementMinimalLoadPort) {
        this.userLoadPort = userLoadPort;
        this.achievementMinimalLoadPort = achievementMinimalLoadPort;
    }

    @Transactional
    @Override
    public User view(UUID id) {
        User user = userLoadPort.loadUser(id);
        Map<UserShoppingActivity, List<UserAchievementActivity>> gameAchievementsMap = populateGameAchievements(user);
        user.setGameAchievements(gameAchievementsMap);
        user.setAchievements(null);
        user.setGames(null);
        return user;
    }

    @Override
    public User view(String username) {
        User user = userLoadPort.loadUser(username);
        Map<UserShoppingActivity, List<UserAchievementActivity>> gameAchievementsMap = populateGameAchievements(user);
        user.setGameAchievements(gameAchievementsMap);
        user.setAchievements(null);
        user.setGames(null);
        return user;
    }


    private Map<UserShoppingActivity, List<UserAchievementActivity>> populateGameAchievements(User user) {
        Map<UserShoppingActivity, List<UserAchievementActivity>> gameAchievementsMap = new HashMap<>();

        for (UserShoppingActivity game : user.getGames()) {
            List<UserAchievementActivity> gameAchievements = getGameAchievements(user, game);
            gameAchievementsMap.put(game, gameAchievements);
        }
        logGameAchievements(gameAchievementsMap);
        return gameAchievementsMap;
    }

    private List<UserAchievementActivity> getGameAchievements(User user, UserShoppingActivity game) {
        String gameName = game.getGameName();
        List<UserAchievementActivity> gameAchievements = new ArrayList<>();
        addUnlockedAchievements(user, gameName, gameAchievements);
        addLockedAchievements(user, gameName, gameAchievements);
        return gameAchievements;
    }


    private void addUnlockedAchievements(User user, String gameName, List<UserAchievementActivity> gameAchievements) {
        for (UserAchievementActivity uaa : user.getAchievements()) {
            if (uaa.getGameName().equals(gameName)) {
                gameAchievements.add(new UserAchievementActivity(uaa.getUserId(), uaa.getAchievementId(), uaa.getAchievementName(), uaa.getGameName(), uaa.getTimestamp(), false
                ));
            }
        }
    }


    private void addLockedAchievements(User user, String gameName, List<UserAchievementActivity> gameAchievements) {
        List<UserAchievementProjection> rawAchievements = achievementMinimalLoadPort.loadAchievementMinimal(gameName);
        for (UserAchievementProjection rawAchievement : rawAchievements) {
            boolean alreadyUnlocked = gameAchievements.stream()
                    .anyMatch(uaa -> uaa.getAchievementName().equals(rawAchievement.getName()));

            if (!alreadyUnlocked) {
                gameAchievements.add(new UserAchievementActivity(
                        user.getUserId(), rawAchievement.getId(), rawAchievement.getName(), rawAchievement.getGameName(), null, true
                ));
            }
        }
    }

    private void logGameAchievements(Map<UserShoppingActivity, List<UserAchievementActivity>> gameAchievementsMap) {
        gameAchievementsMap.forEach((key, value) -> {
            log.info("Game: {}", key.getGameName());
            value.forEach(achievement -> log.info("  Achievement: {}, Locked: {}", achievement.getAchievementName(), achievement.isLocked()));
        });
    }
}
