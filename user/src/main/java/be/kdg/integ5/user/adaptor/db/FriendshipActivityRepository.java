package be.kdg.integ5.user.adaptor.db;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
public interface FriendshipActivityRepository extends JpaRepository<JpaFriendshipActivityEntity, UUID> {
    List<JpaFriendshipActivityEntity> findAllByInviterId(UUID inviterId);
    void deleteByInviterIdAndInviteeId(UUID userId, UUID friendId);
    JpaFriendshipActivityEntity findByInviterIdAndInviteeId(UUID userId, UUID friendId);
}