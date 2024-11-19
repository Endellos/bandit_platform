package be.kdg.integ5.user.port;

import be.kdg.integ5.user.core.commands.UserSignUpCommand;

public interface UserSignUpUseCase {

    void signUp(UserSignUpCommand command);
}
