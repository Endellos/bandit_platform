package be.kdg.integ5.user.adaptor.in.web;
import be.kdg.integ5.common.events.sharedKernel.UserAchievedSomethingEvent;
import be.kdg.integ5.common.events.sharedKernel.UserBoughtGameEvent;
import be.kdg.integ5.user.adaptor.db.UserMapper;
import be.kdg.integ5.user.adaptor.dto.UserDto;
import be.kdg.integ5.user.core.commands.UserAddFriendCommand;
import be.kdg.integ5.user.core.commands.UserRemoveFriendCommand;
import be.kdg.integ5.user.core.commands.UserSignUpCommand;
import be.kdg.integ5.user.core.commands.UserUpdateDemographicCommand;
import be.kdg.integ5.user.port.in.*;
import lombok.extern.slf4j.Slf4j;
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
    private final UserMapper userMapper;
    private final UserAddFriendUseCase userAddFriendUseCase;
    private final UserRemoveFriendUseCase userRemoveFriendUseCase;
    private final UserBoughtNewGameUseCase userBoughtNewGameUseCase;
    private final UserAchievedUseCase userAchievedUseCase;


    public UserController(UserSignUpUseCase userSignUpUseCase,
                          UserDemographicUseCase userUpdateDemographicUseCase,
                          UserViewProfileQuery userViewProfileQuery,
                          UserMapper userMapper, UserAddFriendUseCase userAddFriendUseCase, UserRemoveFriendUseCase userRemoveFriendUseCase, UserBoughtNewGameUseCase userBoughtNewGameUseCase, UserAchievedUseCase userAchievedUseCase) {
        this.userSignUpUseCase = userSignUpUseCase;
        this.userUpdateDemographicUseCase = userUpdateDemographicUseCase;
        this.userViewProfileQuery = userViewProfileQuery;
        this.userMapper = userMapper;
        this.userAddFriendUseCase = userAddFriendUseCase;
        this.userRemoveFriendUseCase = userRemoveFriendUseCase;
        this.userBoughtNewGameUseCase = userBoughtNewGameUseCase;
        this.userAchievedUseCase = userAchievedUseCase;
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
        UserDto dto = userMapper.toDto(userViewProfileQuery.viewProfileAndFriends(userId));
        log.info("User with id {} viewed", userId);
        log.info("User with id {} viewed", dto);
        return ResponseEntity.ok(dto);
    }


    @PostMapping("/add-friend")
    public ResponseEntity<String> addFriend(@RequestBody UserAddFriendCommand command) {
        userAddFriendUseCase.addFriend(command.userId(), command.friendId());
        return ResponseEntity.ok("Friend added successfully");
    }

    @PostMapping("/remove-friend")
    public ResponseEntity<String> removeFriend(@RequestBody UserRemoveFriendCommand command) {
        log.info("Removing friend with id {}", command.friendId());
        log.info("Removing friend with id {}", command.userId());
        userRemoveFriendUseCase.removeFriend(command.userId(), command.friendId());
        return ResponseEntity.ok("Friend removed successfully");
    }



    @PostMapping("/add-game")
    public ResponseEntity<String> addGame(@RequestBody UserBoughtGameEvent event) {
        userBoughtNewGameUseCase.boughtThisGame(event);
        return ResponseEntity.ok("Game added successfully");
    }



    @PostMapping("/achieved")
    public ResponseEntity<String> userAchievedSomeythingEventFromRabbitMQ(@RequestBody UserAchievedSomethingEvent event) {
        userAchievedUseCase.userAchieved(event.userId().toString(), event.achievementId().toString(), event.achievementName(), event.points(), event.timestamp());
        return ResponseEntity.ok("Achievement added successfully");
    }





}