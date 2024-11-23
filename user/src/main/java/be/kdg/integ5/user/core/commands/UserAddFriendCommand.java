package be.kdg.integ5.user.core.commands;

import java.util.UUID;

public record UserAddFriendCommand(
        UUID userId,
        UUID friendId

) {
}
