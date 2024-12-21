package be.kdg.integ5.achievement.adaptor.out.publisher;
import be.kdg.integ5.achievement.port.out.RequestPublishPort;
import be.kdg.integ5.common.events.sharedKernel.AskLLMCommand;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
@Component
public class ChatBotPublisher implements RequestPublishPort {


    private final RabbitTemplate template;

    public ChatBotPublisher(RabbitTemplate template) {
        this.template = template;
    }


    @Override
    public void publish(AskLLMCommand command) {
        final String exchangeName = "llm_exchange";
        final String eventRoutingKey = "request.made";
        template.convertAndSend(exchangeName, eventRoutingKey, command);
    }
}