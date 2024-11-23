package be.kdg.integ5.user.core;
import be.kdg.integ5.user.domain.FriendShipActivity;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.port.in.UserAddFriendUseCase;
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

    public DefaultUserAddFriendUseCase(UserLoadPort userLoadPort,
                                       FriendshipActivityCreatePort friendshipActivityCreatePort) {
        this.userLoadPort = userLoadPort;
        this.friendshipActivityCreatePort = friendshipActivityCreatePort;
    }

    @Transactional
    @Override
    public void addFriend(UUID userId, UUID friendId) {
        User user = userLoadPort.loadUser(userId);
        if (user != null) {
            FriendShipActivity newFriend = user.makeFriend(friendId);
            user.makeFriend(friendId);
            friendshipActivityCreatePort.createFriendshipActivity(newFriend);
        }
    }
}