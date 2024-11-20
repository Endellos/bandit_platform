package be.kdg.integ5.user.core;

import be.kdg.integ5.user.domain.Friend;
import be.kdg.integ5.user.domain.FriendShipActivity;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.port.in.UserRemoveFriendUseCase;
import be.kdg.integ5.user.port.out.FriendshipActivityCreatePort;
import be.kdg.integ5.user.port.out.UserLoadPort;
import org.springframework.stereotype.Service;

@Service
public class DefaultUserRemoveFriendUseCase implements UserRemoveFriendUseCase {



    private final UserLoadPort userLoadPort;
    private final FriendshipActivityCreatePort friendshipActivityCreatePort;

    public DefaultUserRemoveFriendUseCase(UserLoadPort userLoadPort, FriendshipActivityCreatePort friendshipActivityCreatePort) {
        this.userLoadPort = userLoadPort;
        this.friendshipActivityCreatePort = friendshipActivityCreatePort;
    }


    @Override
    public void removeFriend(String disconnecter, String disconnectee) {
        final User user = userLoadPort.loadByUserName(disconnecter);
        final User friend = userLoadPort.loadByUserName(disconnectee);
        final Friend friend1 = new Friend(
                friend.getUserId(), friend.getUsername(), friend.getGender(), friend.getEmail(),
                friend.getFirstName(), friend.getLastName(), friend.getRating(), friend.getBirthDate(), friend.getCountry());
        final FriendShipActivity fa = user.removeFriend(friend1);
        friendshipActivityCreatePort.createFriendshipActivity(fa);

    }
}
