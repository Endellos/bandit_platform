package be.kdg.integ5.user.adaptor.db;
import be.kdg.integ5.user.domain.Gender;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import java.sql.Types;
import java.time.LocalDate;
import java.util.UUID;

@Data
@Entity
@Table(name = "jpa_users")
@NoArgsConstructor
public class JpaUserEntity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    @Column(name = "user_id")
    private UUID id;

    @Column(name = "username", unique = true)
    private String username;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender")
    private Gender gender;

    @Column(name = "email")
    private String email;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Column(name = "country")
    private String country;

    @Column(name = "games_played")
    private int gamesPlayed;

    @Column(name = "games_won")
    private int gamesWon;

    @Column(name = "games_lost")
    private int gamesLost;

    @Column(name = "rating")
    private double rating;
}