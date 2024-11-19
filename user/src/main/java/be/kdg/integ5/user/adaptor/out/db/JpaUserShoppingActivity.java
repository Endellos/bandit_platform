package be.kdg.integ5.user.adaptor.out.db;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import java.sql.Types;
import java.util.UUID;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "jpa_user_shopping_activity")
@Entity
public class JpaUserShoppingActivity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    private UUID id;

    @JdbcTypeCode(Types.VARCHAR)
    private UUID userId;

    @JdbcTypeCode(Types.VARCHAR)
    private UUID gameId;

    @Column(name = "game_name")
    private String gameName;

    @Column(name = "purchase_time_stamp")
    private String purchaseTimeStamp;
}