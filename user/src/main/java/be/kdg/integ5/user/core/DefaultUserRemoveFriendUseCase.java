package be.kdg.integ5.user.core;
import be.kdg.integ5.user.domain.Friend;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.domain.UserFriendShipActivity;
import be.kdg.integ5.user.port.in.UserRemoveFriendUseCase;
import be.kdg.integ5.user.port.out.FriendLoadPort;
import be.kdg.integ5.user.port.out.FriendShipActivityRemovePort;
import be.kdg.integ5.user.port.out.FriendshipActivityLoadPort;
import be.kdg.integ5.user.port.out.UserLoadPort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class DefaultUserRemoveFriendUseCase implements UserRemoveFriendUseCase {

    private final FriendShipActivityRemovePort friendShipActivityRemovePort;
    private final FriendshipActivityLoadPort friendshipActivityLoadPort;
    private final UserLoadPort userLoadPort;
    private final FriendLoadPort friendLoadPort;

    public DefaultUserRemoveFriendUseCase(FriendShipActivityRemovePort friendShipActivityRemovePort,
                                          FriendshipActivityLoadPort friendshipActivityLoadPort,
                                          UserLoadPort userLoadPort,
                                          FriendLoadPort friendLoadPort) {
        this.friendShipActivityRemovePort = friendShipActivityRemovePort;
        this.friendshipActivityLoadPort = friendshipActivityLoadPort;
        this.userLoadPort = userLoadPort;
        this.friendLoadPort = friendLoadPort;
    }

    @Transactional
    @Override
    public void unfriend(UUID userId, UUID friendId) {
        User user = userLoadPort.loadUser(userId);
        if (user == null) throw new IllegalArgumentException("User not found");

        Friend friend = friendLoadPort.loadFriend(friendId);
        if (friend != null) {
            user.unfriend(friend);
        }

        List<UserFriendShipActivity> friendshipActivities = friendshipActivityLoadPort.loadFriendshipActivityById(userId);
        if (friendshipActivities == null || friendshipActivities.isEmpty()) {
            return;
        }

        friendshipActivities.stream()
                .filter(activity -> activity.inviteeId().equals(friendId))
                .findFirst()
                .ifPresent(activity -> friendShipActivityRemovePort.removeFriendshipActivity(userId, friendId));
    }
}
