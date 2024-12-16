package be.kdg.integ5.user.port.in;
import java.time.LocalDate;
import java.util.UUID;
public interface UserDemographicUseCase {
    void updateUserDemographicData(UUID uuid, String country, LocalDate birthDate, String gender);
}