package be.kdg.integ5.user.core;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.port.in.UserViewProfileQuery;
import be.kdg.integ5.user.port.out.UserLoadPort;
import org.springframework.stereotype.Service;
import java.util.UUID;
@Service
public class DefaultUserViewProfileUseCase implements UserViewProfileQuery {

    private final UserLoadPort userLoadPort;

    public DefaultUserViewProfileUseCase(UserLoadPort userLoadPort) {
        this.userLoadPort = userLoadPort;
    }


    @Override
    public User viewProfile(UUID id) {
        return userLoadPort.loadUser(id);
    }
}
