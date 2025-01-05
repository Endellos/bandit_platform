package be.kdg.integ5.achievement.adaptor.out.db;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.JdbcTypeCode;
import java.sql.Types;
import java.util.UUID;

@Data
@Entity
@Table(name = "jpa_games_in_achievement")
public class JpaGameEntityInAchievement {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    private UUID id;

    @Column(name = "name", unique = true)
    private String name;

}
