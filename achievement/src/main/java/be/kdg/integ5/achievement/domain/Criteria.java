package be.kdg.integ5.achievement.domain;
import lombok.Data;
import java.util.UUID;
@Data
public class Criteria {

    private UUID criteriaId;
    private int numGamesPlatyed;
    private int numGamesWon;

}
