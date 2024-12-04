package be.kdg.integ5.user.adaptor.db;
import be.kdg.integ5.user.adaptor.dto.UserDto;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.domain.UserAchievementActivity;
import be.kdg.integ5.user.domain.UserShoppingActivity;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    @Autowired
    private ModelMapper modelMapper;

    public UserDto toDto(User user) {
        UserDto userDto = modelMapper.map(user, UserDto.class);

        user.getGameAchievements().forEach((key, value) -> {
            userDto.getGameAchievements().put(modelMapper.map(key, UserShoppingActivity.class),
                    value.stream().map(activity -> modelMapper.map(activity, UserAchievementActivity.class)).toList());
        });

        return userDto;
    }

    public User toEntity(UserDto userDto) {
        User user = modelMapper.map(userDto, User.class);

        userDto.getGameAchievements().forEach((key, value) -> {
            user.getGameAchievements().put(modelMapper.map(key, UserShoppingActivity.class),
                    value.stream().map(activity -> modelMapper.map(activity, UserAchievementActivity.class)).toList());
        });

        return user;
    }
}
