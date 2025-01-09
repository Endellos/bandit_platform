package be.kdg.integ5.messaging;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQTopology {


    // USER EXCHANGE AND QUEUE ----------------------------------------------------------------------------------


//    @Bean
//    FanoutExchange userSignupExchange() {
//        FanoutExchange exchange = new FanoutExchange("user_signup_exchange");
//        return exchange;
//    }
//
//    @Bean
//    Queue userSignUpQueueToAnalytics() {
//        Queue queue = new Queue("user_signup_analytics_q", false);
//        return queue;
//    }
//
//    @Bean
//    Queue userSignUpQueueToLobby() {
//        Queue queue = new Queue("user_signup_lobby_q", false);
//        return queue;
//    }
//
//    @Bean
//    Binding bindUserSignupExchangeToQueueToLobby() {
//        Binding binding = BindingBuilder.bind(userSignUpQueueToLobby())
//                .to(userSignupExchange());
//        return binding;
//    }


    @Bean
    DirectExchange userSignupExchange() {
        return new DirectExchange("user_signup_exchange");
    }

    // Declare the first queue
    @Bean
    Queue userSignUpQueueToAnalytics() {
        return new Queue("user_signup_analytics_q", false);
    }

    // Declare the second queue
    @Bean
    Queue userSignUpQueueToLobby() {
        return new Queue("user_signup_lobby_q", false);
    }

    // Bind the first queue to the Direct Exchange with routing key "user.signup"
    @Bean
    Binding bindUserSignupExchangeToQueueToAnalytics() {
        return BindingBuilder.bind(userSignUpQueueToAnalytics())
                .to(userSignupExchange())
                .with("user.signup");
    }

    // Bind the second queue to the Direct Exchange with routing key "user.signup"
    @Bean
    Binding bindUserSignupExchangeToQueueToLobby() {
        return BindingBuilder.bind(userSignUpQueueToLobby())
                .to(userSignupExchange())
                .with("user.signup");
    }


    @Bean
    FanoutExchange userBuyingExchange() {
        FanoutExchange exchange = new FanoutExchange("user_buying_exchange");
        return exchange;
    }

    @Bean
    Queue userBoughtNewGameQueueToUser() {
        Queue queue = new Queue("user_bought_game_user_q", false);
        return queue;
    }

    @Bean
    Queue userBoughtNewGameQueueToLobby() {
        Queue queue = new Queue("user_bought_game_lobby_q", false);
        return queue;
    }

    @Bean
    Binding bindUserBuyingExchangeToQueueToUser() {
        Binding binding = BindingBuilder.bind(userBoughtNewGameQueueToUser()).to(userBuyingExchange());
        return binding;
    }

    @Bean
    Binding bindUserBuyingExchangeToQueueToLobby() {
        Binding binding = BindingBuilder.bind(userBoughtNewGameQueueToLobby()).to(userBuyingExchange());
        return binding;
    }



    // ACHIEVEMENT EXCHANGE AND QUEUE ----------------------------------------------------------------------------------


    @Bean
    TopicExchange achievementExchange() {
        TopicExchange exchange = new TopicExchange("achievement_exchange");
        return exchange;
    }

    @Bean
    Queue userAchievedSomethingQueue() {
        Queue queue = new Queue("user_achieved_something_q", false);
        return queue;
    }

    @Bean
    Queue userFinishedAGameSessionQueue() {
        Queue queue = new Queue("user_finished_game_session_q", false);
        return queue;
    }


    @Bean
    Binding bindAchievementExchangeToUserFinishedGameSessionQueue() {
        Binding binding = BindingBuilder.bind(userFinishedAGameSessionQueue())
                .to(achievementExchange())
                .with("user.finished.game.session.q");
        return binding;
    }


    @Bean
    Binding bindAchievementExchangeToUserAchievedSomethingQueue() {
        Binding binding = BindingBuilder.bind(userAchievedSomethingQueue()).to(achievementExchange()).with("user.achieved.something");
        return binding;
    }



    // STORE EXCHANGE AND QUEUE ----------------------------------------------------------------------------------


    @Bean
    TopicExchange storeExchange() {
        TopicExchange exchange = new TopicExchange("store_exchange");
        return exchange;
    }

    @Bean
    Queue storeAddedGameQueue() {
        Queue queue = new Queue("store_added_game_q", false);
        return queue;
    }


    @Bean
    Queue storeAddAchievementToUserMinimalTable() {
        Queue queue = new Queue("store_added_achievement_to_user_minimal_q", true);
        return queue;
    }

    @Bean
    Binding bindStoreExchangeToStoreAddAchievementToUserMinimalTable() {
        Binding binding = BindingBuilder.bind(storeAddAchievementToUserMinimalTable()).to(storeExchange()).with("store.added.achievement.to.user.minimal");
        return binding;
    }


    @Bean
    Queue storeAddedGameQueueForAchievement() {
        Queue queue = new Queue("store_added_game_in_achievement_q", false);
        return queue;
    }

    @Bean
    Binding bindStoreExchangeToStoreAddedGameQueueForAchievement() {
        Binding binding = BindingBuilder.bind(storeAddedGameQueueForAchievement())
                .to(storeExchange())
                .with("store.added.game.in.achievement");
        return binding;
    }


    @Bean
    Binding bindStoreExchangeToStoreAddedGameQueue() {
        Binding binding = BindingBuilder.bind(storeAddedGameQueue())
                .to(storeExchange())
                .with("store.added.game");
        return binding;
    }



    // LOBBY EXCHANGE AND QUEUE ----------------------------------------------------------------------------------

    @Bean
    TopicExchange lobbyExchange() {
        TopicExchange exchange = new TopicExchange("lobby_exchange");
        return exchange;
    }



    @Bean
    Queue lobbyQueue() {
        Queue queue = new Queue("match_making_q", false);
        return queue;
    }



        @Bean
    Binding bindLobbyExchangeToMatchMakingQueue() {
        Binding binding = BindingBuilder.bind(lobbyQueue())
                .to(lobbyExchange())
                .with("game.*.matchmaking");
        return binding;
    }



    // LLM EXCHANGE AND QUEUE ----------------------------------------------------------------------------------

    @Bean
    TopicExchange llmExchange() {
        TopicExchange exchange = new TopicExchange("llm_exchange");
        return exchange;
    }


    @Bean
    Queue llmQueue() {
        Queue queue = new Queue("request_made_q", false);
        return queue;
    }


    @Bean
    Queue llmResponseQueue() {
        Queue queue = new Queue("llm_answered_q", false);
        return queue;
    }


    @Bean
    Binding bindLlmExchangeToResponseReceivedQueue() {
        Binding binding = BindingBuilder.bind(llmResponseQueue())
                .to(llmExchange())
                .with("response.received");
        return binding;
    }


    @Bean
    Binding bindLlmExchangeToRequestMadeQueue() {
        Binding binding = BindingBuilder.bind(llmQueue())
                .to(llmExchange())
                .with("request.made");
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
