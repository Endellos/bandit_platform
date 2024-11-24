package be.kdg.integ5.achievement.adaptor.out.publisher;
import be.kdg.integ5.achievement.port.in.out.UserAchievedSomethingPublishPort;
import be.kdg.integ5.common.events.sharedKernel.UserAchievedSomethingEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class AchievementPublisher implements UserAchievedSomethingPublishPort {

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
}