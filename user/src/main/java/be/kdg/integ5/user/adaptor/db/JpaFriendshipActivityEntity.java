package be.kdg.integ5.user.adaptor.db;
import be.kdg.integ5.user.domain.LinkingAction;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;
@Entity
@Table(name = "friendship_activity")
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
    private UUID id;

    @Column(name = "inviter_id")
    private UUID inviterId;

    @Column(name = "invitee_id")
    private UUID inviteeId;

    @Column(name = "inviter_name")
    private String inviterName;

    @Column(name = "invitee_name")
    private String inviteeName;

    @Column(name = "timestamp")
    private LocalDateTime timestamp;

    @Enumerated(EnumType.STRING)
    @Column(name = "linking_action")
    private LinkingAction linkingAction;
}