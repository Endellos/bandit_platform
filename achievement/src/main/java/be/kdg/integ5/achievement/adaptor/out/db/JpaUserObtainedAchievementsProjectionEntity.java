package be.kdg.integ5.achievement.adaptor.out.db;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.JdbcTypeCode;
import java.sql.Types;
import java.util.UUID;
@Entity
@Table(name = "jpa_user_obtained_achievements_projection")
@Data
public class JpaUserObtainedAchievementsProjectionEntity {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    @JdbcTypeCode(Types.VARCHAR)
    private UUID recordId;

    @Column(name = "user_id")
    private UUID userId;

    @Column(name = "achievement_id")
    private UUID achievementId;

    @Column(name = "game_id")
    private UUID gameId;
}