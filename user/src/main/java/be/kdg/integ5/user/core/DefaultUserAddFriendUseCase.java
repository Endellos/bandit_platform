package be.kdg.integ5.user.core;
import be.kdg.integ5.user.domain.Friend;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.domain.UserFriendShipActivity;
import be.kdg.integ5.user.port.in.UserAddFriendUseCase;
import be.kdg.integ5.user.port.out.FriendLoadPort;
import be.kdg.integ5.user.port.out.FriendshipActivityCreatePort;
import be.kdg.integ5.user.port.out.UserLoadPort;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.UUID;
@Service
@Slf4j
public class DefaultUserAddFriendUseCase implements UserAddFriendUseCase {

    private final UserLoadPort userLoadPort;
    private final FriendshipActivityCreatePort friendshipActivityCreatePort;
    private final FriendLoadPort friendLoadPort;

    public DefaultUserAddFriendUseCase(UserLoadPort userLoadPort,
                                       FriendshipActivityCreatePort friendshipActivityCreatePort, FriendLoadPort friendLoadPort) {
        this.userLoadPort = userLoadPort;
        this.friendshipActivityCreatePort = friendshipActivityCreatePort;
        this.friendLoadPort = friendLoadPort;
    }

    @Transactional
    @Override
    public void addFriend(UUID userId, UUID friendId) {

        User user = userLoadPort.loadUser(userId);
        if (user == null) {
            log.error("User with ID {} not found", userId);
            throw new IllegalArgumentException("User not found");
        }

        if (user.getFriends().stream().anyMatch(friend -> friend.getFriendId().equals(friendId))) {
            return;
        }

        Friend friend = friendLoadPort.loadFriend(friendId);
        if (friend == null) {
            log.error("Friend with ID {} not found", friendId);
            throw new IllegalArgumentException("Friend not found");
        }

        UserFriendShipActivity newFriendshipActivity = user.makeFriend(friend);
        friendshipActivityCreatePort.createFriendshipActivity(newFriendshipActivity);
    }
}