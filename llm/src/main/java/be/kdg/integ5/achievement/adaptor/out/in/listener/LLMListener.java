package be.kdg.integ5.achievement.adaptor.out.in.listener;
import be.kdg.integ5.achievement.port.in.AnswerLLMUseCase;
import be.kdg.integ5.common.events.sharedKernel.LLMAnsweredEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class LLMListener {

    private final AnswerLLMUseCase answerLLMUseCase;

    public LLMListener(AnswerLLMUseCase answerLLMUseCase) {
        this.answerLLMUseCase = answerLLMUseCase;
    }

    @RabbitListener(queues = "llm_answered_q")
    public void handleMessage(LLMAnsweredEvent event) {
        log.info("Received LLMAnsweredEvent: {}", event);
        try {
            answerLLMUseCase.answer(event);
        } catch (Exception e) {
            log.error("Error processing LLMAnsweredEvent: {}", e.getMessage(), e);
        }
    }
}