package be.kdg.integ5.user.adaptor.db;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.time.LocalDateTime;
import java.util.UUID;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "jpa_user_shopping_activity")
public class JpaShoppingActivityEntity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @JdbcTypeCode(Types.VARCHAR)
    @Column(name = "user_id")
    private UUID userId;

    @Column(name = "game_id")
    @JdbcTypeCode(Types.VARCHAR)
    private UUID gameId;

    @Column(name = "game_name")
    private String gameName;

    @Column(name = "description")
    private String description;

    @Column(name = "genre")
    private String genre;

    @Column(name = "price")
    private double price;

    @Column(name = "date")
    private LocalDateTime date;

    @Column(name = "age_limit")
    private int ageLimit;
}