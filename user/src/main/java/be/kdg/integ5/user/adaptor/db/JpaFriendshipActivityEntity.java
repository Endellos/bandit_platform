package be.kdg.integ5.user.adaptor.db;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.time.LocalDateTime;
import java.util.UUID;
@Entity
@Table(name = "jpa_user_friendship_activity")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class JpaFriendshipActivityEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    @JdbcTypeCode(Types.VARCHAR)
    private UUID id;

    @Column(name = "inviter_id")
    @JdbcTypeCode(Types.VARCHAR)
    private UUID inviterId;

    @Column(name = "invitee_id")
    @JdbcTypeCode(Types.VARCHAR)
    private UUID inviteeId;

    @Column(name = "timestamp")
    private LocalDateTime timestamp;

}