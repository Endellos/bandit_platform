package be.kdg.integ5.user.adaptor.out.db.in.web;
import be.kdg.integ5.user.core.commands.UserSignUpCommand;
import be.kdg.integ5.user.core.commands.UserUpdateDemographicCommand;
import be.kdg.integ5.user.port.UserDemographicUseCase;
import be.kdg.integ5.user.port.out.UserSignUpUseCase;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserSignUpUseCase userSignUpUseCase;
    private final UserDemographicUseCase userUpdateDemographicUseCase;


    public UserController(UserSignUpUseCase userSignUpUseCase, UserDemographicUseCase userUpdateDemographicUseCase) {
        this.userSignUpUseCase = userSignUpUseCase;
        this.userUpdateDemographicUseCase = userUpdateDemographicUseCase;
    }

    @PostMapping("/signup")
    public void addNewUser(@RequestBody UserSignUpCommand userSignUpCommand) {
        userSignUpUseCase.signUp(userSignUpCommand);
    }

    @PutMapping("/update-demographics")
    public void updateUserDemographics(@RequestBody UserUpdateDemographicCommand userUpdateDemographicCommand) {
        userUpdateDemographicUseCase.updateDemographicData(
                UUID.fromString(userUpdateDemographicCommand.userId()),
                userUpdateDemographicCommand.country(),
                userUpdateDemographicCommand.birthDate(),
                userUpdateDemographicCommand.gender());
    }
}
