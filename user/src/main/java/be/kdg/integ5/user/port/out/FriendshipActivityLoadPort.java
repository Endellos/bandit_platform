package be.kdg.integ5.user.port.out;

import be.kdg.integ5.user.domain.FriendShipActivity;

import java.util.List;
import java.util.UUID;

public interface FriendshipActivityLoadPort {
    List<FriendShipActivity> loadFriendshipActivityById(UUID userId);
}
