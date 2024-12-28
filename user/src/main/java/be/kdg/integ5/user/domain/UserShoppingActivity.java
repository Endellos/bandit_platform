package be.kdg.integ5.user.domain;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;
import java.util.UUID;
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = {"userId", "gameName"})
public class UserShoppingActivity {
    private UUID userId;
    private UUID gameId;
    private String gameName;
    private String description;
    private String genre;
    private double price;
    private LocalDateTime date;
    private int ageLimit;
}