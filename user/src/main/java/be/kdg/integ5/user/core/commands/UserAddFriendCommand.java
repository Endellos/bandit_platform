package be.kdg.integ5.user.core.commands;

public record UserAddFriendCommand(
        String inviterUsername,
        String friendUsername

) {
}
