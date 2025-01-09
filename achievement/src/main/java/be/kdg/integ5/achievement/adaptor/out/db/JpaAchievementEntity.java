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
@Table(name = "jpa_achievements")
public class JpaAchievementEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @JdbcTypeCode(Types.VARCHAR)
    @Column(name = "id")
    private UUID id;

    @Column(name = "game_id")
    @JdbcTypeCode(Types.VARCHAR)
    private UUID gameId;

    @Column(name = "game_name")
    private String gameName;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "criteria", columnDefinition = "NVARCHAR(MAX)")
    private String criteria;

//    @Column(name = "criteria", columnDefinition = "LONGTEXT")
//    private String criteria;

    @Column(name = "reward_points")
    private int rewardPoints;

}