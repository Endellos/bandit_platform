package be.kdg.integ5.user.port.in;
import be.kdg.integ5.user.domain.User;
import java.util.UUID;

public interface UserViewProfileQuery {

    User viewProfileAndFriends(UUID id);
}