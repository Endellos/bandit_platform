package be.kdg.integ5.achievement.adaptor.out.in.web;
import be.kdg.integ5.achievement.port.in.AskLLMUseCase;
import be.kdg.integ5.common.events.sharedKernel.AskLLMCommand;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
@Slf4j
@RestController
@RequestMapping("/llm")
public class ChatBotController {


    private final AskLLMUseCase askLLMUseCase;


    public ChatBotController(AskLLMUseCase askLLMUseCase) {
        this.askLLMUseCase = askLLMUseCase;
    }


    @PostMapping("/ask")
    public void ask(@RequestBody AskLLMCommand command) {
        askLLMUseCase.ask(command);
    }

}