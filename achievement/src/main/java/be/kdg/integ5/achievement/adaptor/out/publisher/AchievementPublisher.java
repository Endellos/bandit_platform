package be.kdg.integ5.achievement.adaptor.out.publisher;
import be.kdg.integ5.achievement.port.out.AchievementAddPublishPort;
import be.kdg.integ5.achievement.port.out.AchievementImmedietelyObtainedByUserPublishPort;
import be.kdg.integ5.common.events.sharedKernel.Achievement;
import be.kdg.integ5.common.events.sharedKernel.UserAchievedSomethingEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
@Component
public class AchievementPublisher implements AchievementImmedietelyObtainedByUserPublishPort,
        AchievementAddPublishPort {

    private final RabbitTemplate template;

    public AchievementPublisher(RabbitTemplate template) {
        this.template = template;
    }

    @Override
    public void publishUserAchievedSomethingEvent(final UserAchievedSomethingEvent event) {
        // log the class and the function name and the event
        System.out.println("Class: " + this.getClass().getName());
        System.out.println("Function: " + Thread.currentThread().getStackTrace()[1].getMethodName());
        System.out.println("Event: " + event);
        final String exchangeName = "achievement_exchange";
        final String eventRoutingKey = "user.achieved.something";
        template.convertAndSend(exchangeName, eventRoutingKey, event);

    }

    @Override
    public void publishUserAchievedSomethingEvent(Achievement achievement) {
        System.out.println("Class: " + this.getClass().getName());
        System.out.println("Function: " + Thread.currentThread().getStackTrace()[1].getMethodName());
        System.out.println("Achievement: " + achievement);
        final String exchangeName = "store_exchange";
        final String eventRoutingKey = "store.added.achievement.to.user.minimal";
        template.convertAndSend(exchangeName, eventRoutingKey, achievement);
    }
}