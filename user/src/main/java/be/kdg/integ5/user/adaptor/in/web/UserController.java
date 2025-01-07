package be.kdg.integ5.user.adaptor.in.web;
import be.kdg.integ5.common.events.sharedKernel.UserBoughtGameEvent;
import be.kdg.integ5.common.events.sharedKernel.UserFindFriendsWithSameGamesCommand;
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

import java.util.Map;
import java.util.UUID;


@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {


    private final UserSignUpUseCase userSignUpUseCase;
    private final UserDemographicUseCase userUpdateDemographicUseCase;
    private final UserMapper userMapper;
    private final UserAddFriendUseCase userAddFriendUseCase;
    private final UserRemoveFriendUseCase userRemoveFriendUseCase;
    private final UserBoughtNewGameUseCase userBoughtNewGameUseCase;
    private final UserAchievedUseCase userAchievedUseCase;
    private final UserProfileUseCase userProfileUseCase;
    private final UserFindFriendsWithSameGamesUseCase userFindFriendsWithSameGamesUseCase;

    public UserController(UserSignUpUseCase userSignUpUseCase,
                          UserDemographicUseCase userUpdateDemographicUseCase,
                          UserMapper userMapper, UserAddFriendUseCase userAddFriendUseCase,
                          UserRemoveFriendUseCase userRemoveFriendUseCase,
                          UserBoughtNewGameUseCase userBoughtNewGameUseCase,
                          UserAchievedUseCase userAchievedUseCase, UserProfileUseCase userProfileUseCase, UserFindFriendsWithSameGamesUseCase userFindFriendsWithSameGamesUseCase) {
        this.userSignUpUseCase = userSignUpUseCase;
        this.userUpdateDemographicUseCase = userUpdateDemographicUseCase;
        this.userMapper = userMapper;
        this.userAddFriendUseCase = userAddFriendUseCase;
        this.userRemoveFriendUseCase = userRemoveFriendUseCase;
        this.userBoughtNewGameUseCase = userBoughtNewGameUseCase;
        this.userAchievedUseCase = userAchievedUseCase;
        this.userProfileUseCase = userProfileUseCase;
        this.userFindFriendsWithSameGamesUseCase = userFindFriendsWithSameGamesUseCase;
    }


    @PostMapping("/signup")
    public void addNewUser(@RequestBody UserSignUpCommand userSignUpCommand) {
        log.info("Received user sign up request: {}", userSignUpCommand);
        userSignUpUseCase.signUp(userSignUpCommand);
    }


    @PutMapping("/update-demographics")
    public void updateUserDemographics(@RequestBody UserUpdateDemographicCommand userUpdateDemographicCommand) {
        userUpdateDemographicUseCase.updateUserDemographicData(
                UUID.fromString(userUpdateDemographicCommand.userId()),
                userUpdateDemographicCommand.country(),
                userUpdateDemographicCommand.birthDate(),
                userUpdateDemographicCommand.gender());
    }



    @GetMapping("/id/{userId}")
    public ResponseEntity<UserDto> viewUserById(@PathVariable UUID userId) {
        UserDto dto = userMapper.toDto(userProfileUseCase.view(userId));
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<UserDto> viewUserByUserName(@PathVariable String username) {
        UserDto dto = userMapper.toDto(userProfileUseCase.view(username));
        return ResponseEntity.ok(dto);
    }




    @PostMapping("/add-friend")
    public ResponseEntity<String> addFriend(@RequestBody UserAddFriendCommand command) {
        userAddFriendUseCase.addFriend(command.userId(), command.friendId());
        return ResponseEntity.ok("Friend added successfully");
    }



    @PostMapping("/remove-friend")
    public ResponseEntity<String> removeFriend(@RequestBody UserRemoveFriendCommand command) {
        userRemoveFriendUseCase.unfriend(command.userId(), command.friendId());
        return ResponseEntity.ok("Friend removed successfully");
    }



    @PostMapping("/add-game")
    public ResponseEntity<String> addGame(@RequestBody UserBoughtGameEvent event) {
        userBoughtNewGameUseCase.boughtThisGame(event);
        return ResponseEntity.ok("Game added successfully");
    }


    @PostMapping("/friends-with-same-games")
    public ResponseEntity<Map<UUID, String>> findFriendsWithSameGames(@RequestBody UserFindFriendsWithSameGamesCommand command) {
        return ResponseEntity.ok(userFindFriendsWithSameGamesUseCase.findFriendsWithSameGames(command.userId(), command.gameId()));
    }


}