package be.kdg.integ5.lobby.core;

import be.kdg.integ5.lobby.commands.AnswerInviteCommand;
import be.kdg.integ5.lobby.commands.CreateGameSessionCommand;
import be.kdg.integ5.lobby.commands.MakeRoomCommand;
import be.kdg.integ5.lobby.commands.dtos.PlayerDto;
import be.kdg.integ5.lobby.domain.Game;
import be.kdg.integ5.lobby.domain.Player;
import be.kdg.integ5.lobby.domain.Room;
import be.kdg.integ5.lobby.events.GameInvitationEvent;
import be.kdg.integ5.lobby.exceptions.PlayerDoesNotOwnGameException;
import be.kdg.integ5.lobby.exceptions.PlayerNotInQueueException;
import be.kdg.integ5.lobby.ports.in.RoomCommandUseCase;
import be.kdg.integ5.lobby.ports.out.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@Slf4j
public class DefaultRoomCommandUseCase implements RoomCommandUseCase {

    private final PlayerDataPort playerDataPort;
    private final GamePort gamePort;

    private final RoomPort roomPort;

    private final RoomNotificationPort roomNotificationPort;

    private final List<MatchmakingPort>     matchmakingPort;

    public DefaultRoomCommandUseCase(PlayerDataPort playerDataPort, GamePort gamePort, RoomPort roomPort, RoomNotificationPort roomNotificationPort, List<MatchmakingPort> matchmakingPort1) {
        this.playerDataPort = playerDataPort;
        this.gamePort = gamePort;
        this.roomPort = roomPort;
        this.roomNotificationPort = roomNotificationPort;

        this.matchmakingPort = matchmakingPort1;
    }


    @Override
    public UUID createRoom(MakeRoomCommand makeRoomCommand) {
//        get users and game
        Game game = gamePort.getGame(makeRoomCommand.gameId()).orElseThrow();
        Player inviter = playerDataPort.getPlayerWithOutGames(makeRoomCommand.inviterId()).orElseThrow();
        Player invitee = playerDataPort.getPlayerWithOutGames(makeRoomCommand.inviteeId()).orElseThrow();


//        check if both users own the game
        if (!playerDataPort.isPlayerOwnerOfGame(inviter.getId(), game.getId()) || !playerDataPort.isPlayerOwnerOfGame(invitee.getId(), game.getId())) {
            throw new PlayerDoesNotOwnGameException("Both players must own the game");
        }
//        create room
        Room room = new Room(inviter, invitee, game);
        roomPort.addRoom(room);
        log.info("Room created with id: " + room.getRoomId());

//        notify invitee
        roomNotificationPort.notifyInvitee(createGameInvitationEvent(room), invitee.getId());
        return room.getRoomId();




    }

    @Override
    public void acceptInvite(AnswerInviteCommand answerInviteCommand) {
        Room room = validateRoomAndInvitee(answerInviteCommand);

        // Remove the room as it's no longer needed
        roomPort.removeRoom(room.getRoomId());

        // Handle matchmaking
        var routingKey = room.getGame().getRoutingKey();
        var url = room.getGame().getUrl();
        matchmakingPort.forEach(matchmakingPort -> matchmakingPort.handelMatchFound(routingKey, url, createGameSessionCommand(room)));
    }

    @Override
    public void declineInvite(AnswerInviteCommand answerInviteCommand) {
        Room room = validateRoomAndInvitee(answerInviteCommand);

        // Notify the inviter that the invitee has declined
        roomNotificationPort.notifyInviteeDeclined(room.getRoomId(), room.getInviter().getId());
//        remove room
        roomPort.removeRoom(room.getRoomId());
    }


    /**
     * Validates the room and invitee based on the provided command.
     * Checks if the room exists, is not expired, and if the invitee is correct.
     *
     * @param answerInviteCommand The command containing roomId and playerId.
     * @return The validated Room object.
     * @throws IllegalArgumentException If the room is null or expired.
     * @throws PlayerNotInQueueException If the invitee does not match.
     */
    private Room validateRoomAndInvitee(AnswerInviteCommand answerInviteCommand) {
        // Retrieve the room by ID
        Room room = roomPort.findRoomById(answerInviteCommand.roomId());
        if (room == null) {
            throw new IllegalArgumentException("Room does not exist.");
        }

        // Retrieve the invitee by ID
        Player invitee = playerDataPort.getPlayerWithOutGames(answerInviteCommand.playerId()).orElseThrow();

        // Check if the room is expired
        if (room.isExpired()) {
            roomPort.removeRoom(room.getRoomId());
            throw new IllegalArgumentException("Room has expired.");
        }

        // Verify the invitee matches
        if (!invitee.getId().equals(room.getInvitee().getId()) ) {
            throw new PlayerNotInQueueException("Player is not invitee.");
        }

        return room; // Return the validated room
    }


    private GameInvitationEvent createGameInvitationEvent(Room room) {
        return new GameInvitationEvent(room.getRoomId(), room.getInviter().getUsername(), room.getGame().getGameName());
    }

    private CreateGameSessionCommand createGameSessionCommand(Room room) {

       var inviter = room.getInviter();
         var invitee = room.getInvitee();
        PlayerDto inviterDto = new PlayerDto(inviter.getId(), inviter.getUsername());
        PlayerDto inviteeDto = new PlayerDto(invitee.getId(), invitee.getUsername());
        return new CreateGameSessionCommand(inviterDto, inviteeDto);
    }


}
