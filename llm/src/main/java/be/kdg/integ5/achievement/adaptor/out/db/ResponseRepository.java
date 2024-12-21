package be.kdg.integ5.achievement.adaptor.out.db;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface ResponseRepository extends JpaRepository<JpaResponse, UUID> {

    @Query("SELECT r FROM JpaResponse r ORDER BY r.responseTime DESC")
    Optional<JpaResponse> findLatestResponse();
}
