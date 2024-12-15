package be.kdg.integ5.lobby.adaptor.in;

import be.kdg.integ5.lobby.commands.JoinMatchmakingQueueCommand;
import be.kdg.integ5.lobby.commands.MakeRoomCommand;
import be.kdg.integ5.lobby.exceptions.PlayerDoesNotOwnGameException;
import be.kdg.integ5.lobby.ports.in.JoinMatchmakingQueueUseCase;
import org.slf4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class JoinMatchmakingQueueController {

    private final JoinMatchmakingQueueUseCase joinMatchmakingQueueUseCase;

    private  final Logger logger= org.slf4j.LoggerFactory.getLogger(JoinMatchmakingQueueController.class);
    public JoinMatchmakingQueueController(JoinMatchmakingQueueUseCase joinMatchmakingQueueUseCase) {
        this.joinMatchmakingQueueUseCase = joinMatchmakingQueueUseCase;
    }

    @PostMapping("/join-lobby-queue")
    public ResponseEntity<Void> joinLobbyQueue(@RequestBody JoinMatchmakingQueueCommand command) {

        try {
            joinMatchmakingQueueUseCase.joinMatchmakingQueue(command);
            return ResponseEntity.ok().build();
        } catch (PlayerDoesNotOwnGameException e) {
            logger.error(e.getMessage());
            return new ResponseEntity<>(HttpStatus.FORBIDDEN) ;
        }



    }

    @PostMapping("/make-room")
    public ResponseEntity<Void> makeRoom(@RequestBody MakeRoomCommand command) {


        return ResponseEntity.ok().build();
    }

}
