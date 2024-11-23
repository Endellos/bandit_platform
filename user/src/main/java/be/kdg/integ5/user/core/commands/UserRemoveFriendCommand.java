package be.kdg.integ5.user.core.commands;

import java.util.UUID;

public record UserRemoveFriendCommand(UUID userId,
                                      UUID friendId) {
}
