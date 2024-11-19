package be.kdg.integ5.user.port.in;
import be.kdg.integ5.user.domain.Gender;
import java.time.LocalDate;
import java.util.UUID;

public interface UserDemographicUseCase {


    void updateDemographicData(UUID uuid, String country, LocalDate birthDate, Gender gender);


}