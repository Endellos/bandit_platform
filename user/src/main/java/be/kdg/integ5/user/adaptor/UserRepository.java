package be.kdg.integ5.user.adaptor.out.db;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<JpaUserEntity, UUID> {
}
