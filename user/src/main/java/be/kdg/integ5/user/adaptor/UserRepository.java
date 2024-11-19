package be.kdg.integ5.user.adaptor;

import be.kdg.integ5.user.adaptor.db.JpaUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<JpaUserEntity, UUID> {
}
