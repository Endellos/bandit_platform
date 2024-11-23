package be.kdg.integ5.user.domain;
import java.time.LocalDateTime;
import java.util.UUID;
public record FriendShipActivity(
        UUID inviterId,
        UUID inviteeId,
        LocalDateTime timestamp){

}