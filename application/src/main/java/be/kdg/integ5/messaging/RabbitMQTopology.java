package be.kdg.integ5.messaging;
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
    private AmqpAdmin amqpAdmin;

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
    Queue gameAchievementQueryQueue() {
        Queue queue = new Queue("game_achievement_query_q", false);
        amqpAdmin.declareQueue(queue);
        return queue;
    }


    @Bean
    Binding bindUserExchangeToGameAchievementQueryQueue() {
        Binding binding = BindingBuilder.bind(gameAchievementQueryQueue())
                .to(userExchange())
                .with("game.achievement.query");
        amqpAdmin.declareBinding(binding);
        return binding;
    }


    @Bean
    Binding bindUserExchangeToUserBoughtNewGameQueue() {
        Binding binding = BindingBuilder.bind(userBoughtNewGameQueue())
                .to(userExchange())
                .with("user.bought.game");
        amqpAdmin.declareBinding(binding);
        return binding;
    }


    @Bean
    Queue userSignUpQueue() {
        Queue queue = new Queue("signup", false);
        amqpAdmin.declareQueue(queue);
        return queue;
    }

    @Bean
    Binding bindUserExchangeToUserSignUpQueue() {
        Binding binding = BindingBuilder.bind(userSignUpQueue())
                .to(userExchange())
                .with("user.signup");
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
    Queue gameAchievemenrDataQueue() {
        Queue queue = new Queue("game_Achievment_incoming_data_q", false);
        amqpAdmin.declareQueue(queue);
        return queue;
    }

    @Bean
    Queue userFinishedAGameSessionQueue() {
        Queue queue = new Queue("user_finished_game_session_q", false);
        amqpAdmin.declareQueue(queue);
        return queue;
    }


    @Bean
    Binding bindAchievementExchangeToUserFinishedGameSessionQueue() {
        Binding binding = BindingBuilder.bind(userAchievedSomethingQueue())
                .to(achievementExchange())
                .with("user.finished.game.session.q");
        amqpAdmin.declareBinding(binding);
        return binding;
    }

    @Bean
    Binding bindAchievementExchangeToGameAchievementIncomingDataQueue() {
        Binding binding = BindingBuilder.bind(gameAchievemenrDataQueue())
                .to(achievementExchange())
                .with("game.achievement.incoming.data");
        amqpAdmin.declareBinding(binding);
        return binding;
    }


    @Bean
    Binding bindAchievementExchangeToUserAchievedSomethingQueue() {
        Binding binding = BindingBuilder.bind(userAchievedSomethingQueue())
                .to(achievementExchange())
                .with("user.achieved.something");
        amqpAdmin.declareBinding(binding);
        return binding;
    }


    // LOBBY EXCHANGE AND QUEUE ----------------------------------------------------------------------------------

    @Bean
    DirectExchange lobbyExchange() {
        DirectExchange exchange = new DirectExchange("lobby_exchange");
        amqpAdmin.declareExchange(exchange);
        return exchange;
    }


    @Bean
    Queue lobbyQueue() {
        Queue queue = new Queue("match_making_q", false);
        amqpAdmin.declareQueue(queue);
        return queue;
    }


    @Bean
    Binding bindLobbyExchangeToMatchMakingQueue() {
        Binding binding = BindingBuilder.bind(lobbyQueue())
                .to(lobbyExchange())
                .with("potential_match_awaiting");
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
