package be.kdg.integ5.store.adaptor.out.db.publisher;

import be.kdg.integ5.common.events.GameWasAddedEvent;
import be.kdg.integ5.common.events.sharedKernel.UserBoughtGameEvent;
import be.kdg.integ5.store.ports.out.GameAddedPublishPort;
import be.kdg.integ5.store.ports.out.GameWasBoughtPublishPort;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class StorePublisher implements GameWasBoughtPublishPort, GameAddedPublishPort {

    private final RabbitTemplate template;

    public StorePublisher(RabbitTemplate template) {
        this.template = template;
    }

    @Override
    public void publishGameWasBought(UserBoughtGameEvent event) {
        final String exchangeName = "user_exchange";
        final String eventRoutingKey = "user.bought.game";
        template.convertAndSend(exchangeName, eventRoutingKey, event);
    }


    @Override
    public void publishGameAddedEvent(GameWasAddedEvent event) {
        final String exchangeName = "store_exchange";
        final String eventRoutingKey = "store.added.game";
        template.convertAndSend(exchangeName, eventRoutingKey, event);
    }
}
