package be.kdg.integ5.user.core;
import be.kdg.integ5.user.domain.Gender;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.port.in.UserDemographicUseCase;
import be.kdg.integ5.user.port.out.UserUpdatePort;
import be.kdg.integ5.user.port.out.UserLoadPort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.UUID;
@Transactional
@Service
public class DefaultUserDemographicUseCase implements UserDemographicUseCase {


    private final UserUpdatePort userUpdatePort;
    private final UserLoadPort userLoadPort;


    public DefaultUserDemographicUseCase(UserUpdatePort userUpdatePort, UserLoadPort userLoadPort) {
        this.userUpdatePort = userUpdatePort;
        this.userLoadPort = userLoadPort;
    }

    @Override
    public void updateDemographicData(UUID userId, String country, LocalDate birthDate, Gender gender) {
        User user = userLoadPort.loadUser(userId);
        user.setCountry(country);
        user.setBirthDate(birthDate);
        user.setGender(gender);
        userUpdatePort.updateDemographicData(userId, country, birthDate, gender);
    }
}
