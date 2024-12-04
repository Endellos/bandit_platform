package be.kdg.integ5.user.domain;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Getter
@Setter
@ToString
public class User {
    private UUID userId;
    private String username;
    private Gender gender;
    private String email;
    private String firstName;
    private String lastName;
    private int gamesPlayed;
    private int gamesWon;
    private int gamesLost;
    private double rating;
    private LocalDate birthDate;
    private String country;

    private List<Friend> friends = new ArrayList<>();
    private List<UserShoppingActivity> games = new ArrayList<>();
    private List<UserAchievementActivity> achievements = new ArrayList<>();
//    private final Map<UserShoppingActivity, Set<UserAchievementActivity>> gameAchievements = new HashMap<>();

    public UserFriendShipActivity makeFriend(Friend friend) {
        if (!friends.contains(friend)) {
            friends.add(friend);
            return new UserFriendShipActivity(userId, friend.getFriendId(), LocalDateTime.now());
        }
        return null;
    }

    public void unfriend(UUID friendId) {
        if (!friends.contains(friendId)) {
            friends.remove(friendId);
        }
    }

    public List<Friend> getFriends() {
        return new ArrayList<>(friends);
    }
}