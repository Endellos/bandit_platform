package be.kdg.integ5.achievement.adaptor.out.publisher;
import be.kdg.integ5.achievement.port.out.AchievementImmedietelyObtainedByUserRMQPublishPort;
import be.kdg.integ5.common.events.sharedKernel.UserAchievedSomethingEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class AchievementImmedietelyPublisherRMQ implements AchievementImmedietelyObtainedByUserRMQPublishPort {

    private final RabbitTemplate template;

    public AchievementImmedietelyPublisherRMQ(RabbitTemplate template) {
        this.template = template;
    }

    @Override
    public void publishUserAchievedSomethingEvent(final UserAchievedSomethingEvent event) {
        final String exchangeName = "achievement_exchange";
        final String eventRoutingKey = "user.achieved.something";
        template.convertAndSend(exchangeName, eventRoutingKey, event);

    }


}