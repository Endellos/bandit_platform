package be.kdg.integ5.user.core;
import be.kdg.integ5.common.events.sharedKernel.UserRegisteredEvent;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.port.in.UserDemographicUseCase;
import be.kdg.integ5.user.port.out.UserRegisteredPublishPort;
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
    private final UserRegisteredPublishPort userRegisteredPublishPort;


    public DefaultUserDemographicUseCase(UserUpdatePort userUpdatePort, UserLoadPort userLoadPort,
                                         UserRegisteredPublishPort userRegisteredPublishPort) {
        this.userUpdatePort = userUpdatePort;
        this.userLoadPort = userLoadPort;
        this.userRegisteredPublishPort = userRegisteredPublishPort;
    }


    @Transactional
    @Override
    public void updateUserDemographicData(UUID userId, String country, LocalDate birthDate, String gender) {
        User user = userLoadPort.loadUser(userId);
        user.updateDemographicData(country,birthDate,gender);
        final UserRegisteredEvent event = new UserRegisteredEvent(user.getUserId().toString(), user.getUsername(), user.getFirstName(), user.getLastName(), country, gender, birthDate);
        userUpdatePort.updateDemographicData(userId, country, birthDate, gender);
        userRegisteredPublishPort.publishUserRegistered(event);
    }
}