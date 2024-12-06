package be.kdg.integ5.achievement.adaptor.out.publisher;
import be.kdg.integ5.achievement.port.out.AchievementImmedietelyObtainedByUserPublishPort;
import be.kdg.integ5.achievement.port.out.GameAchievementPublishPort;
import be.kdg.integ5.common.events.sharedKernel.Achievement;
import be.kdg.integ5.common.events.sharedKernel.UserAchievedSomethingEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Map;
@Component
public class AchievementPublisher implements AchievementImmedietelyObtainedByUserPublishPort,
        GameAchievementPublishPort {

    private final RabbitTemplate template;

    public AchievementPublisher(RabbitTemplate template) {
        this.template = template;
    }

    @Override
    public void publishUserAchievedSomethingEvent(final UserAchievedSomethingEvent event) {
        final String exchangeName = "achievement_exchange";
        final String eventRoutingKey = "user.achieved.something";
        template.convertAndSend(exchangeName, eventRoutingKey, event);

    }

    @Override
    public void publishGameAchievement(Map<String, List<Achievement>> gameAchievements) {
        final String exchangeName = "achievement_exchange";
        final String eventRoutingKey = "game.achievement.incoming.data";
        template.convertAndSend(exchangeName, eventRoutingKey, gameAchievements);
    }
}