package be.kdg.integ5.user.core;

import be.kdg.integ5.user.domain.Friend;
import be.kdg.integ5.user.domain.UserShoppingActivity;
import be.kdg.integ5.user.port.in.UserFindFriendsWithSameGamesUseCase;
import be.kdg.integ5.user.port.out.FriendLoadPort;
import be.kdg.integ5.user.port.out.ShoppingActivityLoadPort;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
@Service
public class DefaultUserFindsWithTheSameGamesUseCase implements UserFindFriendsWithSameGamesUseCase {

    private final FriendLoadPort friendLoadPort;
    private final ShoppingActivityLoadPort shoppingActivityLoadPort;

    public DefaultUserFindsWithTheSameGamesUseCase(FriendLoadPort friendLoadPort, ShoppingActivityLoadPort shoppingActivityLoadPort) {
        this.friendLoadPort = friendLoadPort;
        this.shoppingActivityLoadPort = shoppingActivityLoadPort;
    }

    @Override
    public Map<UUID, String> findFriendsWithSameGames(UUID userId, UUID gameId) {

        List<Friend> allFriends = friendLoadPort.loadFriends(userId);
        Map<UUID, String> friendsGames = new HashMap<>();

        for (Friend friend : allFriends) {
            List<UserShoppingActivity> games = shoppingActivityLoadPort.loadShoppingActivities(friend.getFriendId());// list of all games for that// friend

            if (games.stream().anyMatch(game -> game.getGameId().equals(gameId))) {
                friendsGames.put(friend.getFriendId(), friend.getUsername());
            }
        }

        return friendsGames;

    }
}
