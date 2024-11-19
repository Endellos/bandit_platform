package be.kdg.integ5.user.domain;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
@Getter
@Setter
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
    private List<User> friends = new ArrayList<>();
    private List<Game> favoriteGames = new ArrayList<>();
    private List<Achievement> achievements = new ArrayList<>();

    public void addFriend(User friend) {
        if (!friends.contains(friend)) {
            friends.add(friend);
        }
    }

    public void removeFriend(User friend) {
        friends.remove(friend);
    }

    public void addFavoriteGame(Game game) {
        if (favoriteGames.stream().noneMatch(fav -> fav.getId().equals(game.getId()))) {
            favoriteGames.add(game);
        }
    }

    public void removeFavoriteGame(UUID gameId) {
        favoriteGames.removeIf(game -> game.getId().equals(gameId));
    }

    public void calculateRating() {
        double winRate = (gamesPlayed > 0) ? (double) gamesWon / gamesPlayed : 0;
        double achievementBonus = achievements.size() * 10;
        double friendBonus = friends.size() * 2;
        double lossPenalty = (gamesLost > 0) ? gamesLost * 0.5 : 0;
        this.rating = (winRate * 100) + achievementBonus + friendBonus - lossPenalty;
    }
}