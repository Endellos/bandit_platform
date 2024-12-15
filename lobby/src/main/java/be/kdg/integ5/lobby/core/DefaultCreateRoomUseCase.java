package be.kdg.integ5.lobby.core;

import be.kdg.integ5.lobby.commands.MakeRoomCommand;
import be.kdg.integ5.lobby.doamin.Game;
import be.kdg.integ5.lobby.doamin.Player;
import be.kdg.integ5.lobby.doamin.Room;
import be.kdg.integ5.lobby.events.GameInvitationEvent;
import be.kdg.integ5.lobby.exceptions.PlayerDoesNotOwnGameException;
import be.kdg.integ5.lobby.ports.in.CreateRoomUseCase;
import be.kdg.integ5.lobby.ports.out.GamePort;
import be.kdg.integ5.lobby.ports.out.PlayerDataPort;
import be.kdg.integ5.lobby.ports.out.RoomNotificationPort;
import be.kdg.integ5.lobby.ports.out.RoomPort;
import org.springframework.stereotype.Component;

@Component
public class DefaultCreateRoomUseCase implements CreateRoomUseCase {

    private final PlayerDataPort playerDataPort;
    private final GamePort gamePort;

    private final RoomPort roomPort;

    private final RoomNotificationPort roomNotificationPort;

    public DefaultCreateRoomUseCase(PlayerDataPort playerDataPort, GamePort gamePort, RoomPort roomPort, RoomNotificationPort roomNotificationPort) {
        this.playerDataPort = playerDataPort;
        this.gamePort = gamePort;
        this.roomPort = roomPort;
        this.roomNotificationPort = roomNotificationPort;
    }


    @Override
    public void createRoom(MakeRoomCommand makeRoomCommand) {
//        get users and game
        Game game = gamePort.getGame(makeRoomCommand.gameId()).orElseThrow();
        Player inviter = playerDataPort.getPlayer(makeRoomCommand.player1Id()).orElseThrow();
        Player invitee = playerDataPort.getPlayer(makeRoomCommand.player2Id()).orElseThrow();


//        check if both users own the game
        if (!playerDataPort.isPlayerOwnerOfGame(inviter.getId(), game.getId()) || !playerDataPort.isPlayerOwnerOfGame(invitee.getId(), game.getId())) {
            throw new PlayerDoesNotOwnGameException("Both players must own the game");
        }
//        create room
        Room room = new Room(inviter, invitee, game);
        roomPort.addRoom(room);

//        notify invitee
        roomNotificationPort.notifyInvitee(createGameInvitationEvent(room), invitee.getId());




    }

    private GameInvitationEvent createGameInvitationEvent(Room room) {
        return new GameInvitationEvent(room.getRoomId(), room.getInviter().getUsername(), room.getGame().getGameName());
    }
}
