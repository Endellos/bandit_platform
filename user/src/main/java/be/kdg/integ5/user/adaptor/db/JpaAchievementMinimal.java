package be.kdg.integ5.user.adaptor.db;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import java.sql.Types;
import java.util.UUID;
@Data
@NoArgsConstructor
@Entity
@Table(name = "jpa_achievement_minimal_in_user")
public class JpaAchievementMinimal {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @JdbcTypeCode(Types.VARCHAR)
    private UUID id;

    @Column(name = "name")
    private String name;

    @Column(name = "game_name")
    private String gameName;

    @Column(name = "description")
    private String description;

    @Column(name = "points")
    private int points;
}