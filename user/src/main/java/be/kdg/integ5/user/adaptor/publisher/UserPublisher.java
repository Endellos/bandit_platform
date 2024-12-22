package be.kdg.integ5.user.adaptor.publisher;
import be.kdg.integ5.common.events.sharedKernel.UserRegisteredEvent;
import be.kdg.integ5.user.port.out.UserRegisteredPublishPort;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
@Component
public class UserPublisher  implements UserRegisteredPublishPort {

    private final RabbitTemplate template;

    public UserPublisher(RabbitTemplate template) {
        this.template = template;
    }

    @Override
    public void publishUserRegistered(UserRegisteredEvent event) {
        final String exchangeName = "user_signup_exchange";
        final String eventRoutingKey = "user.signup";
        template.convertAndSend(exchangeName, eventRoutingKey, event);
    }
}
