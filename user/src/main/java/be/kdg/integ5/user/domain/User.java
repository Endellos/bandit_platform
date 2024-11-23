package be.kdg.integ5.user.domain;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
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

    // after researching i decided to use uuids to avoid excessive user data.
    private List<UUID> friendIds = new ArrayList<>();


    public FriendShipActivity makeFriend(UUID friendId) {
        if (!friendIds.contains(friendId)) {
            friendIds.add(friendId);
            return new FriendShipActivity(userId, friendId, LocalDateTime.now());
        }
        return null;
    }

    public void unfriend(UUID friendId) {
        if (!friendIds.contains(friendId)) {
            friendIds.remove(friendId);
        }
    }

    public List<UUID> getFriendIds() {
        return new ArrayList<>(friendIds);
    }
}
