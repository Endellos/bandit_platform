package be.kdg.integ5.achievement.adaptor.out.in.web;
import be.kdg.integ5.achievement.port.in.AnswerLLMUseCase;
import be.kdg.integ5.achievement.port.in.AskLLMUseCase;
import be.kdg.integ5.common.events.sharedKernel.AskLLMCommand;
import be.kdg.integ5.common.events.sharedKernel.LLMAnsweredEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
@Slf4j
@RestController
@RequestMapping("/llm")
public class ChatBotController {

    private final AskLLMUseCase ask;
    private final AnswerLLMUseCase answer;

    public ChatBotController(AskLLMUseCase ask, AnswerLLMUseCase answer) {
        this.ask = ask;
        this.answer = answer;
    }

    @PostMapping("/ask")
    public void ask(@RequestBody AskLLMCommand command) {
        ask.ask(command);
    }

    @PostMapping("/answer")
    public void answer(@RequestBody LLMAnsweredEvent event) {
        answer.answer(event);
    }
}