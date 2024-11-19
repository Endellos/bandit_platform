package be.kdg.integ5.user.adaptor.out.db;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.UUID;
@Entity
@Data
@Table(name = "achievements")
public class JpaAchievementEntity {
    @Id
    private UUID id;
    private String title;
}