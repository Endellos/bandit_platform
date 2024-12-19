package be.kdg.integ5.user.core;
import be.kdg.integ5.user.core.commands.UserSignUpCommand;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.port.in.UserSignUpUseCase;
import be.kdg.integ5.user.port.out.UserCreatePort;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.UUID;
@Slf4j
@Transactional
@Service
public class DefaultUserSignUpUseCase implements UserSignUpUseCase {

    private final UserCreatePort userCreatePort;


    public DefaultUserSignUpUseCase(UserCreatePort userCreatePort) {
        this.userCreatePort = userCreatePort;
    }

    @Override
    public void signUp(UserSignUpCommand command) {
        userCreatePort.singUpUser(User.signUp(UUID.fromString(command.userId()), command.username(), command.email(), command.firstName(), command.lastName()));
    }
}