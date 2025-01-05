package be.kdg.integ5.achievement.adaptor.out.in.listener;

import be.kdg.integ5.achievement.port.in.AchievementEvaluationForUserFinishedGameUseCase;

import be.kdg.integ5.common.events.EventMessage;
import be.kdg.integ5.common.events.sharedKernel.GameTerminatedEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Slf4j
public class AchievementListener {

    private ObjectMapper objectMapper;
    private final AchievementEvaluationForUserFinishedGameUseCase achievementEvaluationForUserFinishedGameUseCase;

    public AchievementListener(ObjectMapper objectMapper, AchievementEvaluationForUserFinishedGameUseCase achievementEvaluationForUserFinishedGameUseCase) {
        this.objectMapper = objectMapper;
        this.achievementEvaluationForUserFinishedGameUseCase = achievementEvaluationForUserFinishedGameUseCase;
    }


    @RabbitListener(queues = "user_finished_game_session_q")
    public void handleUserAchievedSomethingEvent(EventMessage eventMessage) {
        log.info("Received GameTerminatedEvent: {}", eventMessage.getEventBody());
        try {
            // Validate that eventBody is not null or empty
            if (eventMessage.getEventBody() == null || eventMessage.getEventBody().isEmpty()) {
                log.error("Event body is empty or null");
                return;
            }

            // Parse the eventBody manually (it's a string containing JSON)
            String eventBody = eventMessage.getEventBody();
            JsonNode eventJsonNode = objectMapper.readTree(eventBody);

            // Parse the eventBody string into a JSONObject
            // Manually extract values from the JsonNode
            String gameName = eventJsonNode.get("gameName").asText();
            UUID sessionId = UUID.fromString(eventJsonNode.get("sessionId").asText());
            UUID userId = UUID.fromString(eventJsonNode.get("playerId").asText());

            // Extract userPerformance as a raw JSON string
            String userPerformance = eventJsonNode.get("userPerformance").toString();

            GameTerminatedEvent event = new GameTerminatedEvent(gameName, userId, sessionId, userPerformance);
            achievementEvaluationForUserFinishedGameUseCase.evaluateUserAchievements(event);

        } catch (JsonProcessingException e) {
            log.error("Error deserializing the event body: {}", eventMessage.getEventBody(), e);
        } catch (Exception e) {
            log.error("Error while evaluating user achievements", e);
        }
    }

}
//    @RabbitListener(queues = "user_finished_game_session_q")
//    public void handleUserAchievedSomethingEvent(final GameTerminatedEvent event) {
//        log.info("Received UserAchievedSomethingEvent: {}", event);
//        try {
//            achievementEvaluationForUserFinishedGameUseCase.evaluateUserAchievements(event);
//        } catch (Exception e) {
//            log.error("Error while evaluating user achievements", e);
//        }
//
//
//    }



