package be.kdg.integ5.user.core;
import be.kdg.integ5.user.domain.AchievementMinimal;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.domain.UserAchievementActivity;
import be.kdg.integ5.user.domain.UserShoppingActivity;
import be.kdg.integ5.user.port.in.UserProfileUseCase;
import be.kdg.integ5.user.port.out.AchievementMinimalLoadPort;
import be.kdg.integ5.user.port.out.UserLoadPort;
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

    @Override
    public User view(UUID id) {
        // Step 1: Load user and initialize final achievement set
        User user = userLoadPort.loadUser(id);
        Set<UserAchievementActivity> finalAchievements = new HashSet<>();

        // Step 2: Add unlocked achievements from user's current data
        for (UserAchievementActivity uaa : user.getAchievements()) {
            finalAchievements.add(new UserAchievementActivity(
                    uaa.getUserId(),
                    uaa.getAchievementId(),
                    uaa.getAchievementName(),
                    uaa.getGameName(),
                    uaa.getTimestamp(),
                    false // Mark as unlocked
            ));
        }

        // Step 3: Process raw achievements from the database
        for (UserShoppingActivity game : user.getGames()) {
            String gameName = game.gameName();
            List<AchievementMinimal> rawAchievements = achievementMinimalLoadPort.loadAchievementMinimal(gameName);

            for (AchievementMinimal rawAchievement : rawAchievements) {
                // Check if the achievement is already unlocked
                boolean alreadyUnlocked = user.getAchievements().stream()
                        .anyMatch(uaa -> uaa.getAchievementName().equals(rawAchievement.getName()));

                if (!alreadyUnlocked) {
                    // Add the raw achievement as locked
                    finalAchievements.add(new UserAchievementActivity(
                            user.getUserId(), // User ID
                            rawAchievement.getId(), // Achievement ID
                            rawAchievement.getName(), // Name
                            rawAchievement.getGameName(), // Game Name
                            null, // Timestamp (not achieved yet)
                            true // Mark as locked
                    ));
                }
            }
        }

        // Step 4: Assign final achievements to the user and return
        user.setAchievements(new ArrayList<>(finalAchievements)); // Convert to List if needed
        return user;
    }

}
