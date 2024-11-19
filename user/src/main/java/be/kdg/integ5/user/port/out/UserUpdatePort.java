package be.kdg.integ5.user.port.out;
import be.kdg.integ5.user.domain.Gender;
import java.time.LocalDate;
import java.util.UUID;

public interface UserUpdatePort {

    void updateDemographicData(UUID userId, String country, LocalDate birth, Gender gender);
}
