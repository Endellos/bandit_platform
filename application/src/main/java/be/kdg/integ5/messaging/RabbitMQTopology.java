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
    Binding bindUserExchangeToUserBoughtNewGameQueue() {
        Binding binding = BindingBuilder.bind(userBoughtNewGameQueue())
                .to(userExchange())
                .with("user.bought.game");
        amqpAdmin.declareBinding(binding);
        return binding;
    }


    @Bean
    Queue userSignUpQueue() {
        Queue queue = new Queue("user_signup_q", false);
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
    Binding bindAchievementExchangeToUserAchievedSomethingQueue() {
        Binding binding = BindingBuilder.bind(userAchievedSomethingQueue())
                .to(achievementExchange())
                .with("user.achieved.something");
        amqpAdmin.declareBinding(binding);
        return binding;
    }
    // STORE EXCHANGE AND QUEUE ----------------------------------------------------------------------------------


    @Bean
    TopicExchange storeExchange() {
        TopicExchange exchange = new TopicExchange("store_exchange");
        amqpAdmin.declareExchange(exchange);
        return exchange;
    }

    @Bean
    Queue storeAddedGameQueue() {
        Queue queue = new Queue("store_added_game_q", false);
        amqpAdmin.declareQueue(queue);
        return queue;
    }


    @Bean
    Binding bindStoreExchangeToStoreAddedGameQueue() {
        Binding binding = BindingBuilder.bind(storeAddedGameQueue())
                .to(storeExchange())
                .with("store.added.game");
        amqpAdmin.declareBinding(binding);
        return binding;
    }



    // LOBBY EXCHANGE AND QUEUE ----------------------------------------------------------------------------------

    @Bean
    TopicExchange lobbyExchange() {
        TopicExchange exchange = new TopicExchange("lobby_exchange");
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
                .with("game.*.matchmaking");
        amqpAdmin.declareBinding(binding);
        return binding;
    }



    // LLM EXCHANGE AND QUEUE ----------------------------------------------------------------------------------

    @Bean
    TopicExchange llmExchange() {
        TopicExchange exchange = new TopicExchange("llm_exchange");
        amqpAdmin.declareExchange(exchange);
        return exchange;
    }

    @Bean
    Queue llmQueue() {
        Queue queue = new Queue("request_made_q", false);
        amqpAdmin.declareQueue(queue);
        return queue;
    }
    // response received queue
    @Bean
    Queue llmResponseQueue() {
        Queue queue = new Queue("response_received_q", false);
        amqpAdmin.declareQueue(queue);
        return queue;
    }


    @Bean
    Binding bindLlmExchangeToResponseReceivedQueue() {
        Binding binding = BindingBuilder.bind(llmResponseQueue())
                .to(llmExchange())
                .with("response.received");
        amqpAdmin.declareBinding(binding);
        return binding;
    }


    @Bean
    Binding bindLlmExchangeToRequestMadeQueue() {
        Binding binding = BindingBuilder.bind(llmQueue())
                .to(llmExchange())
                .with("request.made");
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
