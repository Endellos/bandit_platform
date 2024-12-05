package be.kdg.integ5.user.adaptor.publisher;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
@Component
public class UserPublisher {

    private final RabbitTemplate template;

    public UserPublisher(RabbitTemplate template) {
        this.template = template;
    }


}