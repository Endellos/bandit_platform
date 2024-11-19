package be.kdg.integ5.store.adapters.config;


import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQModuleTopology {


    public static final String GAME_EVENTS_FAN_OUT = "game-events";
    public static final String GAME_EVENTS_QUEUE = "game-queue";

    public static final String STORE_EVENTS_FAN_OUT = "store-events";
    public static final String STORE_EVENTS_QUEUE = "store-queue";

    @Bean
    FanoutExchange gameEventsExchange() {
        return new FanoutExchange(GAME_EVENTS_FAN_OUT);
    }

    @Bean
    Queue gameEventsQueue() {
        return new Queue(GAME_EVENTS_QUEUE);
    }

    @Bean
    Binding gameEventsBinding(FanoutExchange gameEventsExchange, Queue gameEventsQueue) {
        return BindingBuilder.bind(gameEventsQueue).to(gameEventsExchange);
    }

    @Bean
    FanoutExchange storeEventsExchange() {
        return new FanoutExchange(STORE_EVENTS_FAN_OUT);
    }

    @Bean
    Queue storeEventsQueue() {
        return new Queue(STORE_EVENTS_QUEUE);
    }

    @Bean
    Binding storeEventsBinding(FanoutExchange storeEventsExchange, Queue storeEventsQueue) {
        return BindingBuilder.bind(storeEventsQueue).to(storeEventsExchange);
    }
}
