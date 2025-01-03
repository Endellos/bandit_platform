package be.kdg.integ5.lobby.domain;


import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Used for playing with friends
 *
 */
public class Room {

    private UUID roomId;

    private Player inviter;
    private Player invitee;
    private Game game;


    private LocalDateTime expiryTime;

    private RoomStatus status;

    public Room(Player inviter, Player player2, Game game) {
        this.roomId = UUID.randomUUID();
        this.inviter = inviter;
        this.invitee = player2;
        this.game = game;
        this.status = RoomStatus.WAITING;
        this.expiryTime = LocalDateTime.now().plusMinutes(5);
    }

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expiryTime);
    }

    public Player getInviter() {
        return inviter;
    }

    public void setInviter(Player inviter) {
        this.inviter = inviter;
    }

    public Player getInvitee() {
        return invitee;
    }

    public void setInvitee(Player invitee) {
        this.invitee = invitee;
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public LocalDateTime getExpiryTime() {
        return expiryTime;
    }

    public void setExpiryTime(LocalDateTime expiryTime) {
        this.expiryTime = expiryTime;
    }

    public RoomStatus getStatus() {
        return status;
    }

    public void setStatus(RoomStatus status) {
        this.status = status;
    }

    public UUID getRoomId() {
        return roomId;
    }

    public void setRoomId(UUID roomId) {
        this.roomId = roomId;
    }
    public Player getOtherPlayer(UUID playerId) {
        if (playerId == null) {
            return null; // Handle the case where playerId is null.
        }
        if (inviter != null && playerId.equals(inviter.getId())) {
            return invitee;
        } else if (invitee != null && playerId.equals(invitee.getId())) {
            return inviter;
        }
        return null; // Return null if no match is found.
    }
    public boolean isPlayerInRoom(UUID playerId) {
        return playerId != null && (playerId.equals(inviter.getId()) || playerId.equals(invitee.getId()));
    }

}
