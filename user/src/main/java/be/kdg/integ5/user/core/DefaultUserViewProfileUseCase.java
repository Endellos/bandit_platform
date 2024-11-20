package be.kdg.integ5.user.core;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.port.in.UserViewProfileQuery;
import be.kdg.integ5.user.port.out.UserLoadPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.UUID;
@Slf4j
@Service
public class DefaultUserViewProfileUseCase implements UserViewProfileQuery {

    private final UserLoadPort userLoadPort;

    public DefaultUserViewProfileUseCase(UserLoadPort userLoadPort) {
        this.userLoadPort = userLoadPort;
    }

    @Override
    public User viewProfileAndFriends(UUID id) {
        User user =  userLoadPort.loadUser(id);
        log.info(user.toString());
        return user;
    }
}
