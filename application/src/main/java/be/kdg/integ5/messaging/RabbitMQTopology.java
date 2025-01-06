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
    FanoutExchange userSignupExchange() {
        // Create a Fanout Exchange for broadcasting "user.signup" messages
        FanoutExchange exchange = new FanoutExchange("user_signup_exchange");
        amqpAdmin.declareExchange(exchange);
        return exchange;
    }

    @Bean
    Queue userSignUpQueueToAnalytics() {

        Queue queue = new Queue("user_signup_analytics_q", false);
        amqpAdmin.declareQueue(queue);
        return queue;
    }

    @Bean
    Queue userSignUpQueueToLobby() {

        Queue queue = new Queue("user_signup_lobby_q", false);
        amqpAdmin.declareQueue(queue);
        return queue;
    }

//    @Bean
//    Binding bindUserSignupExchangeToQueueToAnalytics() {
//
//        Binding binding = BindingBuilder.bind(userSignUpQueueToAnalytics())
//                .to(userSignupExchange());
//        amqpAdmin.declareBinding(binding);
//        return binding;
//    }

    @Bean
    Binding bindUserSignupExchangeToQueueToLobby() {
        // Bind the second queue to the Fanout Exchange
        Binding binding = BindingBuilder.bind(userSignUpQueueToLobby())
                .to(userSignupExchange());
        amqpAdmin.declareBinding(binding);
        return binding;
    }

    @Bean
    FanoutExchange userBuyingExchange() {
        // Create a Fanout Exchange for broadcasting "user.bought.game" messages
        FanoutExchange exchange = new FanoutExchange("user_buying_exchange");
        amqpAdmin.declareExchange(exchange);
        return exchange;
    }

    @Bean
    Queue userBoughtNewGameQueueToUser() {
        // Queue 1 for consumer 1 (buying event)
        Queue queue = new Queue("user_bought_game_user_q", false);
        amqpAdmin.declareQueue(queue);
        return queue;
    }

    @Bean
    Queue userBoughtNewGameQueueToLobby() {
        // Queue 2 for consumer 2 (buying event)
        Queue queue = new Queue("user_bought_game_lobby_q", false);
        amqpAdmin.declareQueue(queue);
        return queue;
    }

    @Bean
    Binding bindUserBuyingExchangeToQueueToUser() {
        // Bind the first queue to the Fanout Exchange
        Binding binding = BindingBuilder.bind(userBoughtNewGameQueueToUser())
                .to(userBuyingExchange());
        amqpAdmin.declareBinding(binding);
        return binding;
    }

    @Bean
    Binding bindUserBuyingExchangeToQueueToLobby() {
        // Bind the second queue to the Fanout Exchange
        Binding binding = BindingBuilder.bind(userBoughtNewGameQueueToLobby())
                .to(userBuyingExchange());
        amqpAdmin.declareBinding(binding);
        return binding;
    }



    // ACHIEVEMENT EXCHANGE AND QUEUE ----------------------------------------------------------------------------------



    @Bean
    DirectExchange achievementExchange() {
        DirectExchange exchange = new DirectExchange("achievement_exchange");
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
        Binding binding = BindingBuilder.bind(userFinishedAGameSessionQueue())
                .to(achievementExchange())
                .with("user_finished_game_session");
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
    Queue storeAddedGameQueueForAchievement() {
        Queue queue = new Queue("store_added_game_in_achievement_q", false);
        amqpAdmin.declareQueue(queue);
        return queue;
    }

    @Bean
    Binding bindStoreExchangeToStoreAddedGameQueueForAchievement() {
        Binding binding = BindingBuilder.bind(storeAddedGameQueueForAchievement())
                .to(storeExchange())
                .with("store.added.game.in.achievement");
        amqpAdmin.declareBinding(binding);
        return binding;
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

    @Bean
    Queue llmResponseQueue() {
        Queue queue = new Queue("llm_answered_q", false);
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
