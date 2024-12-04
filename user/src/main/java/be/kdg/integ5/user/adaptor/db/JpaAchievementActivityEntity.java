package be.kdg.integ5.user.adaptor.db;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.JdbcTypeCode;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.UUID;
@Table(name = "jpa_user_achievement_activity")
@Entity
@Data
public class JpaAchievementActivityEntity{

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID activityId;

    @Column(name = "player_id")
    @JdbcTypeCode(Types.VARCHAR)
    private UUID userId;

    @Column(name = "ach_id")
    @JdbcTypeCode(Types.VARCHAR)
    private UUID achievementId;

    @Column(name = "ach_name")
    private String achievementName;

    @Column(name = "game_name")
    private String gameName;

    @Column(name = "ach_points")
    private int points;

    @Column(name = "timestamp")
    private LocalDateTime timestamp;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "is_locked")
    private boolean isLocked;
}