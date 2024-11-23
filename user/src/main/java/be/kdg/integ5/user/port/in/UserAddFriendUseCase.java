package be.kdg.integ5.user.port.in;

import java.util.UUID;

public interface UserAddFriendUseCase {
    void addFriend(UUID inviter, UUID invitee);
}