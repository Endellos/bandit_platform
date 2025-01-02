package be.kdg.integ5.lobby.adaptor.in.web;

import be.kdg.integ5.lobby.commands.AnswerInviteCommand;
import be.kdg.integ5.lobby.commands.MakeRoomCommand;
import be.kdg.integ5.lobby.exceptions.PlayerDoesNotOwnGameException;
import be.kdg.integ5.lobby.exceptions.PlayerNotInQueueException;
import be.kdg.integ5.lobby.ports.in.RoomCommandUseCase;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping
@Slf4j
public class RoomsController {
    private final RoomCommandUseCase roomCommandUseCase;

    public RoomsController(RoomCommandUseCase roomCommandUseCase) {
        this.roomCommandUseCase = roomCommandUseCase;
    }


    @PostMapping("/invite")
    public ResponseEntity<UUID> makeRoom(@RequestBody MakeRoomCommand command) {
        try {
           UUID roomId =  roomCommandUseCase.createRoom(command);
            return ResponseEntity.ok().body(roomId);
        } catch (PlayerDoesNotOwnGameException e) {
            log.error(e.getMessage());
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }




    }

    @PostMapping("/accept-invite")
    public ResponseEntity<Void> acceptInvite(@RequestBody AnswerInviteCommand command) {
        try {
            roomCommandUseCase.acceptInvite(command);
        } catch (IllegalArgumentException|PlayerNotInQueueException  e) {
            log.error(e.getMessage());
            if (e instanceof PlayerNotInQueueException)
                return new ResponseEntity<>(HttpStatus.FORBIDDEN);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok().build();
    }

    @PostMapping("/decline-invite")
    public ResponseEntity<Void> declineInvite(@RequestBody AnswerInviteCommand command) {
        try {
            roomCommandUseCase.declineInvite(command);
        } catch (IllegalArgumentException e) {
            log.error(e.getMessage());
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
        return ResponseEntity.ok().build();
    }
}
