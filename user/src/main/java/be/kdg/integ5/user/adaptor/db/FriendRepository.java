package be.kdg.integ5.user.adaptor.db;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
public interface FriendRepository extends JpaRepository<JpaFriendEntity, UUID> {}