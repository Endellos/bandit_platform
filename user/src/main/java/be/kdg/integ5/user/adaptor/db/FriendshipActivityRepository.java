package be.kdg.integ5.user.adaptor.db;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;
public interface FriendshipActivityRepository extends JpaRepository<JpaFriendshipActivityEntity, UUID> {
    List<JpaFriendshipActivityEntity> findAllByUserId(UUID inviterId);
    void deleteByUserIdAndFriendId(UUID userId, UUID friendId);
}