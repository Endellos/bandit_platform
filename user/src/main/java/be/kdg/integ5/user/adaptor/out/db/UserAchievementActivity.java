package be.kdg.integ5.user.adaptor.out.db;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.JdbcTypeCode;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "user_achievement_activity")
@Entity
@Data
public class UserAchievementActivity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    private UUID id;

    @Column(name = "user_id")
    @JdbcTypeCode(Types.VARCHAR)
    private UUID userId;

    @Column(name = "achievement_id")
    @JdbcTypeCode(Types.VARCHAR)
    private UUID achievementId;

    @Column(name = "game_id")
    @JdbcTypeCode(Types.VARCHAR)
    private UUID gameId;

    @Column(name = "achievement_name")
    private String achievementName;

    @Column(name = "achievement_timestamp")
    private LocalDateTime achievementTimestamp;








}
