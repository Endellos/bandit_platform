package be.kdg.integ5.user.adaptor;
import be.kdg.integ5.user.adaptor.UserRepository;
import be.kdg.integ5.user.adaptor.db.JpaUserEntity;
import be.kdg.integ5.user.domain.Gender;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.port.out.UserUpdatePort;
import be.kdg.integ5.user.port.out.UserCreatePort;
import be.kdg.integ5.user.port.out.UserLoadPort;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.NoSuchElementException;
import java.util.UUID;

@Repository
public class UserDBAdaptor implements UserCreatePort, UserLoadPort, UserUpdatePort {


    private final UserRepository userRepository;

    public UserDBAdaptor(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void singUpUser(User user) {
        JpaUserEntity jpaUserEntity = new JpaUserEntity();
        jpaUserEntity.setFirstName(user.getFirstName());
        jpaUserEntity.setLastName(user.getLastName());
        jpaUserEntity.setId(user.getUserId());
        jpaUserEntity.setEmail(user.getEmail());
        jpaUserEntity.setCountry(user.getCountry());
        jpaUserEntity.setBirthDate(user.getBirthDate());
        jpaUserEntity.setRating(user.getRating());
        jpaUserEntity.setGamesLost(user.getGamesLost());
        jpaUserEntity.setGamesWon(user.getGamesWon());
        jpaUserEntity.setBirthDate(user.getBirthDate());
        jpaUserEntity.setUsername(user.getUsername());
        userRepository.save(jpaUserEntity);
    }



    @Override
    public User loadUser(UUID userId) {
        JpaUserEntity jpaUserEntity = userRepository.findById(userId).orElseThrow();
        User user = new User();
        user.setFirstName(jpaUserEntity.getFirstName());
        user.setLastName(jpaUserEntity.getLastName());
        user.setUserId(jpaUserEntity.getId());
        user.setEmail(jpaUserEntity.getEmail());
        user.setCountry(jpaUserEntity.getCountry());
        user.setBirthDate(jpaUserEntity.getBirthDate());
        user.setRating(jpaUserEntity.getRating());
        user.setGamesLost(jpaUserEntity.getGamesLost());
        user.setGamesWon(jpaUserEntity.getGamesWon());
        user.setGender(jpaUserEntity.getGender());
        user.setUsername(jpaUserEntity.getUsername());
        return user;
    }


    @Override
    public void updateDemographicData(UUID userId, String country, LocalDate birth, Gender gender) {
        JpaUserEntity jpaUserEntity = userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("User with ID " + userId + " not found"));
        jpaUserEntity.setCountry(country);
        jpaUserEntity.setBirthDate(birth);
        jpaUserEntity.setGender(gender);
        userRepository.save(jpaUserEntity);
    }

}