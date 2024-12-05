package be.kdg.integ5.user.adaptor.dto;
import be.kdg.integ5.user.domain.UserAchievementActivity;
import be.kdg.integ5.user.domain.Gender;
import be.kdg.integ5.user.domain.UserShoppingActivity;
import lombok.Data;
import java.time.LocalDate;
import java.util.*;
@Data
public class UserDto {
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

    private List<FriendDto> friends;
    private List<UserShoppingActivity> games;
    private List<UserAchievementActivity> achievements;
    private Map<UserShoppingActivity, List<UserAchievementActivity>> gameAchievements = new HashMap<>();
}