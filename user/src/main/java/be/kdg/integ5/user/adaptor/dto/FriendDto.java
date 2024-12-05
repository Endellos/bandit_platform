package be.kdg.integ5.user.adaptor.dto;
import be.kdg.integ5.user.domain.UserShoppingActivity;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
@Data
public class FriendDto {
    private UUID friendId;
    private String username;
    private double rating;
    private String country;
    private List<UserShoppingActivity> games = new ArrayList<>();
}