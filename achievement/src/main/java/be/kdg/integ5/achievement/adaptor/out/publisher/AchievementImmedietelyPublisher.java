package be.kdg.integ5.achievement.adaptor.out.publisher;
import be.kdg.integ5.achievement.port.out.AchievementImmedietelyObtainedByUserPublishPort;
import be.kdg.integ5.common.events.sharedKernel.UserAchievedSomethingEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class AchievementImmedietelyPublisher implements AchievementImmedietelyObtainedByUserPublishPort {

    private final RabbitTemplate template;

    public AchievementImmedietelyPublisher(RabbitTemplate template) {
        this.template = template;
    }

    @Override
    public void publishUserAchievedSomethingEvent(final UserAchievedSomethingEvent event) {
        final String exchangeName = "achievement_exchange";
        final String eventRoutingKey = "user.achieved.something";
        template.convertAndSend(exchangeName, eventRoutingKey, event);

    }
}