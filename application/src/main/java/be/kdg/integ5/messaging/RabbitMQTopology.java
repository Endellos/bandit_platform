package be.kdg.integ5.messaging;
import be.kdg.integ5.achievement.domain.Achievement;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQTopology {

    @Autowired
    private AmqpAdmin amqpAdmin; // Spring's RabbitMQ admin to declare resources.


    // USER EXCHANGE AND QUEUE ----------------------------------------------------------------------------------

    @Bean
    TopicExchange userExchange() {
        TopicExchange exchange = new TopicExchange("user_exchange");
        amqpAdmin.declareExchange(exchange);
        return exchange;
    }


    @Bean
    Queue userBoughtNewGameQueue() {
        Queue queue = new Queue("user_bought_game_q", false);
        amqpAdmin.declareQueue(queue);
        return queue;
    }


    @Bean
    Binding bindUserExchangeToUserBoughtNewGameQueue() {
        Binding binding = BindingBuilder.bind(userBoughtNewGameQueue())
                .to(userExchange())
                .with("user.bought.game");
        amqpAdmin.declareBinding(binding);
        return binding;
    }

    // ACHIEVEMENT EXCHANGE AND QUEUE ----------------------------------------------------------------------------------

    @Bean
    TopicExchange achievementExchange() {
        TopicExchange exchange = new TopicExchange("achievement_exchange");
        amqpAdmin.declareExchange(exchange);
        return exchange;
    }

    @Bean
    Queue userAchievedSomethingQueue() {
        Queue queue = new Queue("user_achieved_something_q", false);
        amqpAdmin.declareQueue(queue);
        return queue;
    }

    @Bean
    Binding bindAchievementExchangeToUserAchievedSomethingQueue() {
        Binding binding = BindingBuilder.bind(userAchievedSomethingQueue())
                .to(achievementExchange())
                .with("user.achieved.something");
        amqpAdmin.declareBinding(binding);
        return binding;
    }


    // RABBIT TEMPLATE AND MESSAGE CONVERTER ----------------------------------------------------------------------------------
    @Bean
    RabbitTemplate rabbitTemplate(final ConnectionFactory connectionFactory) {
        final var rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(producerJackson2MessageConverter());
        return rabbitTemplate;
    }

    @Bean
    Jackson2JsonMessageConverter producerJackson2MessageConverter() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        return new Jackson2JsonMessageConverter(objectMapper);
    }
}