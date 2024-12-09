package be.kdg.integ5.lobby.adaptor.in;

import be.kdg.integ5.lobby.commands.JoinLobbyQueueCommand;
import be.kdg.integ5.lobby.ports.in.JoinLobbyQueueUseCase;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class JoinLobbyQueueController {

    private final JoinLobbyQueueUseCase joinLobbyQueueUseCase;

    public JoinLobbyQueueController(JoinLobbyQueueUseCase joinLobbyQueueUseCase) {
        this.joinLobbyQueueUseCase = joinLobbyQueueUseCase;
    }

    @PostMapping("/join-lobby-queue")
    public void joinLobbyQueue(@RequestBody JoinLobbyQueueCommand command) {

        joinLobbyQueueUseCase.joinLobbyQueue(command);


    }
}
