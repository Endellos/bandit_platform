package be.kdg.integ5.user.core;
import be.kdg.integ5.user.core.commands.UserSignUpCommand;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.port.out.UserSignUpUseCase;
import be.kdg.integ5.user.port.out.UserCreatePort;
import be.kdg.integ5.user.port.out.UserLoadPort;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.UUID;
@Slf4j
@Transactional
@Service
public class DefaultUserSignUpUseCase implements UserSignUpUseCase {

    private final UserCreatePort userCreatePort;
    private final UserLoadPort userLoadPort;

    public DefaultUserSignUpUseCase(UserCreatePort userCreatePort, UserLoadPort userLoadPort) {
        this.userCreatePort = userCreatePort;
        this.userLoadPort = userLoadPort;
    }

    @Override
    public void signUp(UserSignUpCommand command) {
        User user = new User();
        user.setFirstName(command.firstName());
        user.setLastName(command.lastName());
        user.setEmail(command.email());
        user.setUserId(UUID.fromString(command.userId()));
        user.setUsername(command.username());
        userCreatePort.singUpUser(user);
    }
}