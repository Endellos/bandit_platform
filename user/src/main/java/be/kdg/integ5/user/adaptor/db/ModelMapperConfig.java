package be.kdg.integ5.user.adaptor.db;

import be.kdg.integ5.user.adaptor.dto.UserDto;
import be.kdg.integ5.user.domain.User;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        modelMapper.addMappings(new PropertyMap<User, UserDto>() {
            @Override
            protected void configure() {
                map(source.getGameAchievements(), destination.getGameAchievements());
            }
        });

        return modelMapper;
    }
}
