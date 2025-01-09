package be.kdg.integ5.user.core;
import be.kdg.integ5.common.events.sharedKernel.Achievement;
import be.kdg.integ5.user.port.in.AchievementIncommingAddUseCade;
import be.kdg.integ5.user.port.out.AchievementMinimalCreatePort;
import org.springframework.stereotype.Service;
@Service
public class DefaultAchievementWasAddedUseCase implements AchievementIncommingAddUseCade {

    private final AchievementMinimalCreatePort achievementMinimalCreatePort;

    public DefaultAchievementWasAddedUseCase(AchievementMinimalCreatePort achievementMinimalCreatePort) {
        this.achievementMinimalCreatePort = achievementMinimalCreatePort;
    }

    @Override
    public void achievementIncommingAdd(Achievement achievement) {
        achievementMinimalCreatePort.createAchievementMinimal(achievement);

    }
}
