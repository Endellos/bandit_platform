package be.kdg.integ5.user.adaptor.db;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface JpaUserRepository extends JpaRepository<JpaUserEntity, UUID> {
    @Query("SELECT u FROM JpaUserEntity u WHERE u.username = ?1")
    Optional<JpaUserEntity> findByUsername(String username);
}
