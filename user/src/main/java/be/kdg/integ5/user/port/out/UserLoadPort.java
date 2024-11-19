package be.kdg.integ5.user.port.out;

import be.kdg.integ5.user.domain.User;

import java.util.UUID;

public interface UserLoadPort {
    User loadUser(UUID userId);
    User loadByUserName(String userName);
}
