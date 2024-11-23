package be.kdg.integ5.user.core;

import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.port.in.UserRemoveFriendUseCase;
import be.kdg.integ5.user.port.out.FriendShipActivityRemovePort;
import be.kdg.integ5.user.port.out.UserLoadPort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DefaultUserRemoveFriendUseCase implements UserRemoveFriendUseCase {



    private final UserLoadPort userLoadPort;
    private final FriendShipActivityRemovePort friendShipActivityRemovePort;

    public DefaultUserRemoveFriendUseCase(UserLoadPort userLoadPort, FriendShipActivityRemovePort friendShipActivityRemovePort) {
        this.userLoadPort = userLoadPort;
        this.friendShipActivityRemovePort = friendShipActivityRemovePort;
    }

    @Transactional
    @Override
    public void removeFriend(UUID userId, UUID friendId) {
        User user = userLoadPort.loadUser(userId);
        if ((user != null)) {
            user.unfriend(friendId);
            friendShipActivityRemovePort.removeFriendshipActivity(userId, friendId);
        }

    }
}
