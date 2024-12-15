package be.kdg.integ5.lobby.adaptor.in;

import be.kdg.integ5.lobby.commands.JoinMatchmakingQueueCommand;
import be.kdg.integ5.lobby.commands.MakeRoomCommand;
import be.kdg.integ5.lobby.exceptions.PlayerDoesNotOwnGameException;
import be.kdg.integ5.lobby.exceptions.PlayerNotInQueueException;
import be.kdg.integ5.lobby.ports.in.CreateRoomUseCase;
import be.kdg.integ5.lobby.ports.in.MatchmakingQueueCommandUseCase;
import org.slf4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping
public class JoinMatchmakingQueueController {

    private final MatchmakingQueueCommandUseCase matchmakingQueueCommandUseCase;

    private final CreateRoomUseCase createRoomUseCase;

    private  final Logger logger= org.slf4j.LoggerFactory.getLogger(JoinMatchmakingQueueController.class);
    public JoinMatchmakingQueueController(MatchmakingQueueCommandUseCase matchmakingQueueCommandUseCase, CreateRoomUseCase createRoomUseCase) {
        this.matchmakingQueueCommandUseCase = matchmakingQueueCommandUseCase;
        this.createRoomUseCase = createRoomUseCase;
    }

    @PostMapping("/join-lobby-queue")
    public ResponseEntity<Void> joinLobbyQueue(@RequestBody JoinMatchmakingQueueCommand command) {

        try {
            matchmakingQueueCommandUseCase.joinMatchmakingQueue(command);
            return ResponseEntity.ok().build();
        } catch (PlayerDoesNotOwnGameException e) {
            logger.error(e.getMessage());
            return new ResponseEntity<>(HttpStatus.FORBIDDEN) ;
        }



    }

    @PostMapping("/leave-lobby-queue")
    public ResponseEntity<Void> leaveLobbyQueue(@RequestParam UUID playerId) {
        try {
            matchmakingQueueCommandUseCase.leaveMatchmakingQueue(playerId);
        } catch (PlayerNotInQueueException e) {
            logger.error(e.getMessage());
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST) ;
        }

        return ResponseEntity.ok().build();
    }

    @PostMapping("/make-room")
    public ResponseEntity<Void> makeRoom(@RequestBody MakeRoomCommand command) {
        try {
            createRoomUseCase.createRoom(command);
        } catch (PlayerDoesNotOwnGameException e) {
            logger.error(e.getMessage());
            return new ResponseEntity<>(HttpStatus.FORBIDDEN) ;
        }


        return ResponseEntity.ok().build();

    }

}
