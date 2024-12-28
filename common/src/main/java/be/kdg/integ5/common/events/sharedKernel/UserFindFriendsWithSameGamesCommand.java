package be.kdg.integ5.common.events.sharedKernel;
import java.util.UUID;
public record UserFindFriendsWithSameGamesCommand(
        UUID userId,
        UUID gameId
) {}