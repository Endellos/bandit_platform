package be.kdg.integ5.user.port.in;

import java.util.UUID;

public interface UserRemoveFriendUseCase {
    void removeFriend(UUID userId, UUID friendId);
}
