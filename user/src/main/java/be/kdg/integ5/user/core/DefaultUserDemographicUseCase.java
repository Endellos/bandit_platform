package be.kdg.integ5.user.core;

import be.kdg.integ5.common.events.sharedKernel.UserRegisteredEvent;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.port.in.UserDemographicUseCase;
import be.kdg.integ5.user.port.out.ShoppingActivityCreatePort;
import be.kdg.integ5.user.port.out.UserLoadPort;
import be.kdg.integ5.user.port.out.UserRegisteredPublishPort;
import be.kdg.integ5.user.port.out.UserUpdatePort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
@Service
public class DefaultUserDemographicUseCase implements UserDemographicUseCase {


    private final UserUpdatePort userUpdatePort;
    private final UserLoadPort userLoadPort;
    private final UserRegisteredPublishPort userRegisteredPublishPort;
    private final ShoppingActivityCreatePort shoppingActivityCreatePort;


    public DefaultUserDemographicUseCase(UserUpdatePort userUpdatePort, UserLoadPort userLoadPort, UserRegisteredPublishPort userRegisteredPublishPort, ShoppingActivityCreatePort shoppingActivityCreatePort) {
        this.userUpdatePort = userUpdatePort;
        this.userLoadPort = userLoadPort;
        this.userRegisteredPublishPort = userRegisteredPublishPort;
        this.shoppingActivityCreatePort = shoppingActivityCreatePort;
    }


    @Transactional
    @Override
    public void updateUserDemographicData(UUID userId, String country, LocalDate birthDate, String gender) {
        User user = userLoadPort.loadUser(userId);
        user.updateDemographicData(country,birthDate,gender);
        final UserRegisteredEvent event = new UserRegisteredEvent(user.getUserId().toString(), user.getUsername(), user.getFirstName(), user.getLastName(), country, gender, birthDate);
        userUpdatePort.updateDemographicData(userId, country, birthDate, gender);
        shoppingActivityCreatePort.createShoppingActivity(userId, UUID.fromString("1a2b3c4d-5678-90ab-cdef-1234567890ab"), "BattleShip", "A thrilling game of strategy and wit", "STRATEGY", 10.0, LocalDateTime.now(), 3);
        userRegisteredPublishPort.publishUserRegistered(event);
    }
}