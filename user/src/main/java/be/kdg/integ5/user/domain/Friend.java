package be.kdg.integ5.user.domain;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
@Data
public class Friend {
    private UUID friendId;
    private String username;
    private double rating;
    private String country;
    private List<UserShoppingActivity> games = new ArrayList<>();
}
// friend class is a minimized version of the user class
// since a user has a list of friends I decided to not use user objects as friends so that we dont have to retrieve every friend's friends and so on(lesse db interaction)