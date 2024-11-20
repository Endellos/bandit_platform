package be.kdg.integ5.user.core.commands;

public record UserRemoveFriendCommand( String inviterUsername,
                                       String friendUsername) {
}
