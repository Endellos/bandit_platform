package be.kdg.integ5.llm.adaptor.in.web;

import be.kdg.integ5.llm.port.in.AskLLMUseCase;
import be.kdg.integ5.common.events.sharedKernel.AskLLMCommand;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<String> ask(@RequestBody AskLLMCommand command) {
        log.info("Received AskLLMCommand: {}", command);

        String response = askLLMUseCase.ask(command);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
