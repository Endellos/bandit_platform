package be.kdg.integ5.user.core;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.port.in.UserDemographicUseCase;
import be.kdg.integ5.user.port.out.UserUpdatePort;
import be.kdg.integ5.user.port.out.UserLoadPort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.UUID;
@Service
public class DefaultUserDemographicUseCase implements UserDemographicUseCase {


    private final UserUpdatePort userUpdatePort;
    private final UserLoadPort userLoadPort;


    public DefaultUserDemographicUseCase(UserUpdatePort userUpdatePort, UserLoadPort userLoadPort) {
        this.userUpdatePort = userUpdatePort;
        this.userLoadPort = userLoadPort;
    }

    @Transactional
    @Override
    public void updateUserDemographicData(UUID userId, String country, LocalDate birthDate, String gender) {
        User user = userLoadPort.loadUser(userId);
        user.updateDemographicData(country,birthDate,gender);
        userUpdatePort.updateDemographicData(userId, country, birthDate, gender);
    }
}