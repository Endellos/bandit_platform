package be.kdg.integ5.user.adaptor.in.web;
import be.kdg.integ5.user.adaptor.db.UserMapper;
import be.kdg.integ5.user.adaptor.dto.UserDto;
import be.kdg.integ5.user.core.commands.UserSignUpCommand;
import be.kdg.integ5.user.core.commands.UserUpdateDemographicCommand;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.port.in.UserDemographicUseCase;
import be.kdg.integ5.user.port.in.UserSignUpUseCase;
import be.kdg.integ5.user.port.in.UserViewProfileQuery;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {

    private final UserSignUpUseCase userSignUpUseCase;
    private final UserDemographicUseCase userUpdateDemographicUseCase;
    private final UserViewProfileQuery userViewProfileQuery;
    private UserMapper userMapper;


    public UserController(UserSignUpUseCase userSignUpUseCase,
                          UserDemographicUseCase userUpdateDemographicUseCase,
                          UserViewProfileQuery userViewProfileQuery,
                          UserMapper userMapper) {
        this.userSignUpUseCase = userSignUpUseCase;
        this.userUpdateDemographicUseCase = userUpdateDemographicUseCase;
        this.userViewProfileQuery = userViewProfileQuery;
        this.userMapper = userMapper;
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

    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> viewUser(@PathVariable UUID userId) {
        UserDto dto = userMapper.toDto(userViewProfileQuery.viewProfile(userId));
        log.info("User with id {} viewed", userId);
        log.info("User with id {} viewed", dto);
        return ResponseEntity.ok(dto);
    }
}
