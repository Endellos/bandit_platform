package be.kdg.integ5.achievement.adaptor.out.db;
import be.kdg.integ5.achievement.domain.GameResult;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.JdbcTypeCode;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.UUID;
@Table(name = "user_games_activity")
@Entity
@Data
public class JpaUserFinishedGameActivityEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @JdbcTypeCode(Types.VARCHAR)
    @Column(name = "activity_id")
    private UUID id;

    @Column(name = "user_id")
    private UUID userId;

    @Column(name = "game_id")
    private UUID gameId;

    @Column(name = "activity_date")
    private LocalDateTime activityDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "game_result")
    private GameResult gameResult;

    @Column(name = "number_of_moves")
    private int numberOfMoves;

    @Column(name = "duration")
    private int duration;

}
