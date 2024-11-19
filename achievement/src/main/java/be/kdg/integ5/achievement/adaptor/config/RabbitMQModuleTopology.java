package be.kdg.integ5.achievement.adaptor.config;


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

}
