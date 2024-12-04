package be.kdg.integ5.user.adaptor.publisher;
import be.kdg.integ5.user.port.out.GetAchievementForEachGameQueryUsingPublisherPort;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserPublisher implements GetAchievementForEachGameQueryUsingPublisherPort {

    private final RabbitTemplate template;

    public UserPublisher(RabbitTemplate template) {
        this.template = template;
    }

    @Override
    public void getAllRawGameAchievementQuery(List<String> games) {
        final String exchangeName = "user_exchange";
        final String eventRoutingKey = "game.achievement.query";
        template.convertAndSend(exchangeName, eventRoutingKey, games);
    }
}