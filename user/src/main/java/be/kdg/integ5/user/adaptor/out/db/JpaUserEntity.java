package be.kdg.integ5.user.adaptor.out.db;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import java.sql.Types;
import java.time.LocalDate;
import java.util.UUID;

@Data
@Entity
@Table(name = "users")
@NoArgsConstructor
public class JpaUserEntity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    @Column(name = "user_id")
    private UUID id;

    @Column(name = "email_as_username", nullable = false)
    private String username;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Column(name = "country")
    private String country;

    @Column(name = "games_played", nullable = false)
    private int gamesPlayed;

    @Column(name = "games_won", nullable = false)
    private int gamesWon;

    @Column(name = "games_lost", nullable = false)
    private int gamesLost;

    @Column(name = "rating", nullable = false)
    private double rating;

}
