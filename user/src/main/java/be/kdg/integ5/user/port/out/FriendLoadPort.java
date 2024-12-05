package be.kdg.integ5.user.port.out;
import be.kdg.integ5.user.domain.Friend;

import java.util.List;
import java.util.UUID;
public interface FriendLoadPort {
    List<Friend> loadFriends(UUID userId);
    Friend loadFriend(UUID friendId);
}