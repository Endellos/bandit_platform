package be.kdg.integ5.user.port.out;

import be.kdg.integ5.user.domain.UserFriendShipActivity;

import java.util.List;
import java.util.UUID;

public interface FriendshipActivityLoadPort {
    List<UserFriendShipActivity> loadFriendshipActivityById(UUID userId);
}
