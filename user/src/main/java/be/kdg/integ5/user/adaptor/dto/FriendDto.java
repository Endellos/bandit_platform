package be.kdg.integ5.user.adaptor.dto;
import lombok.Data;
import java.util.UUID;
@Data
public class FriendDto {
    private UUID friendId;
    private String username;
    private double rating;
    private String country;
}