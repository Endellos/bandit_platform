package be.kdg.integ5.user.core;
import be.kdg.integ5.user.domain.Friend;
import be.kdg.integ5.user.domain.FriendShipActivity;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.port.in.UserAddFriendUseCase;
import be.kdg.integ5.user.port.out.FriendshipActivityCreatePort;
import be.kdg.integ5.user.port.out.UserLoadPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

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

    @Override
    public void addFriend(String inviter, String invitee) {
        final User user = userLoadPort.loadByUserName(inviter);
        final User friend = userLoadPort.loadByUserName(invitee);
        final Friend friend1 = new Friend(
                friend.getUserId(), friend.getUsername(), friend.getGender(), friend.getEmail(), friend.getFirstName(), friend.getLastName(), friend.getRating(), friend.getBirthDate(), friend.getCountry());

        final FriendShipActivity fa = user.addFriend(friend1);
        log.info("Friendship activity created: {}", fa);
        friendshipActivityCreatePort.createFriendshipActivity(fa);
    }
}