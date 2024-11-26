package be.kdg.integ5.user.port.out;

import java.time.LocalDateTime;

public interface FriendShipCreatePort {
    void createFriendShip(String userId, String friendId, LocalDateTime timeStamp);
}
