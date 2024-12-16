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
    private String gender;
    private String email;
    private String firstName;
    private String lastName;
    private int gamesPlayed;
    private int gamesWon;
    private int gamesLost;
    private double rating;
    private LocalDate birthDate;
    private String country;

    private List<Friend> friends = new ArrayList<>(); // this is a list of friends a user have and when a user is loaded it is loaded with his friends
    private List<UserShoppingActivity> games = new ArrayList<>(); // this is a list of games a user have and when a user is loaded it is loaded with his games
    private List<UserAchievementActivity> achievements = new ArrayList<>(); // this is a list of achievements a user have for each game these are achievements that are obtained already
    private Map<UserShoppingActivity, List<UserAchievementActivity>> gameAchievements = new HashMap<>(); // this is a map of the user games and al achievements that are obtained and unlocked for those games and the ones that are not unlocked too

    public UserFriendShipActivity makeFriend(Friend friend) {
        if (!friends.contains(friend)) {
            friends.add(friend);
            return new UserFriendShipActivity(userId, friend.getFriendId(), LocalDateTime.now());
        }
        return null;
    }


    public static User signUp(UUID userId, String username, String email, String firstName, String lastName) {
        User user = new User();
        user.userId = userId;
        user.username = username;
        user.email = email;
        user.firstName = firstName;
        user.lastName = lastName;
        user.gamesPlayed = 0;
        user.gamesWon = 0;
        user.gamesLost = 0;
        user.rating = 0.0;
        user.friends = new ArrayList<>();
        user.games = new ArrayList<>();
        user.achievements = new ArrayList<>();
        user.gameAchievements = new HashMap<>();
        user.birthDate = null;
        user.country = null;
        return user;
    }

    public void updateDemographicData(String country, LocalDate birthDate, String gender) {
        this.country = country;
        this.birthDate = birthDate;
        this.gender = gender;
    }

    public void unfriend(Friend friend) {
        if (circleOfFriends().contains(friend)) {
            friends.remove(friend);
        }
    }

    public List<Friend> circleOfFriends() {
        return friends;
    }
}