package be.kdg.integ5.achievement.adaptor.out.db;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import java.sql.Types;
import java.util.UUID;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "achievements")
public class JpaAchievementEntity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    private UUID achievementId;

    @Column(name = "game_id")
    @JdbcTypeCode(Types.VARCHAR)
    private UUID gameId;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "criteria")
    private String criteria;

    @Column(name = "reward_points")
    private int rewardPoints;
}