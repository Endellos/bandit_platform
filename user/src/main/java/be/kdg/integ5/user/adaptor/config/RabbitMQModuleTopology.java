package be.kdg.integ5.user.adaptor.config;


import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQModuleTopology {


    public static final String ACHIEVEMENT_EVENTS_FAN_OUT = "achievement-events";
    public static final String ACHIEVEMENT_EVENTS_QUEUE = "achievement-queue";

    public static final String GAME_EVENTS_FAN_OUT = "game-events";
    public static final String GAME_EVENTS_QUEUE = "game-queue";

    @Bean
    FanoutExchange achievementEventsExchange() {
        return new FanoutExchange(ACHIEVEMENT_EVENTS_FAN_OUT);
    }

    @Bean
    Queue achievementEventsQueue() {
        return new Queue(ACHIEVEMENT_EVENTS_QUEUE);
    }

    @Bean
    Binding achievementEventsBinding(FanoutExchange achievementEventsExchange, Queue achievementEventsQueue) {
        return BindingBuilder.bind(achievementEventsQueue).to(achievementEventsExchange);
    }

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
}
