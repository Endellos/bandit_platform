package be.kdg.integ5.user.core;
import be.kdg.integ5.user.domain.UserFriendShipActivity;
import be.kdg.integ5.user.port.in.UserRemoveFriendUseCase;
import be.kdg.integ5.user.port.out.FriendShipActivityRemovePort;
import be.kdg.integ5.user.port.out.FriendshipActivityLoadPort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;
@Service
public class DefaultUserRemoveFriendUseCase implements UserRemoveFriendUseCase {

    private final FriendShipActivityRemovePort friendShipActivityRemovePort;
    private final FriendshipActivityLoadPort friendshipActivityLoadPort;

    public DefaultUserRemoveFriendUseCase(FriendShipActivityRemovePort friendShipActivityRemovePort,
                                          FriendshipActivityLoadPort friendshipActivityLoadPort) {
        this.friendShipActivityRemovePort = friendShipActivityRemovePort;
        this.friendshipActivityLoadPort = friendshipActivityLoadPort;
    }

    @Transactional
    @Override
    public void removeFriend(UUID userId, UUID friendId) {
        final List<UserFriendShipActivity> fa = friendshipActivityLoadPort.loadFriendshipActivityById(userId);
        for (UserFriendShipActivity f : fa) {
            if (f.inviteeId().equals(friendId)) {
                friendShipActivityRemovePort.removeFriendshipActivity(userId, friendId);
            }
        }
    }
}