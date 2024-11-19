package be.kdg.integ5.user.adaptor.db;
import be.kdg.integ5.user.domain.FriendShipActivity;
import be.kdg.integ5.user.domain.Gender;
import be.kdg.integ5.user.domain.User;
import be.kdg.integ5.user.port.out.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;

@Slf4j
@Repository
public class UserDBAdaptor implements UserCreatePort, UserLoadPort, UserUpdatePort,
        FriendshipActivityCreatePort, FriendshipActivityDeletePort, FriendshipActivityLoadPort {

    private final JpaUserRepository userRepository;
    private final FriendshipActivityRepository friendshipActivityRepository;

    public UserDBAdaptor(JpaUserRepository userRepository, FriendshipActivityRepository friendshipActivityRepository) {
        this.userRepository = userRepository;
        this.friendshipActivityRepository = friendshipActivityRepository;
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
    public User loadByUserName(String userName) {
        log.info("Loading user by username: {}", userName);
        Optional<JpaUserEntity> jpaUserEntity = userRepository.findByUsername(userName);

        if (jpaUserEntity.isPresent()) {
            User user = new User();
            user.setFirstName(jpaUserEntity.get().getFirstName());
            user.setLastName(jpaUserEntity.get().getLastName());
            user.setUserId(jpaUserEntity.get().getId());
            user.setEmail(jpaUserEntity.get().getEmail());
            user.setCountry(jpaUserEntity.get().getCountry());
            user.setBirthDate(jpaUserEntity.get().getBirthDate());
            user.setRating(jpaUserEntity.get().getRating());
            user.setGamesLost(jpaUserEntity.get().getGamesLost());
            user.setGamesWon(jpaUserEntity.get().getGamesWon());
            user.setGender(jpaUserEntity.get().getGender());
            user.setUsername(jpaUserEntity.get().getUsername());
            return user;
        } else {
            throw new NoSuchElementException("User with username " + userName + " not found");
        }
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

    @Override
    public List<FriendShipActivity> loadFriendshipActivityById(UUID userId) {
        List<JpaFriendshipActivityEntity> jpaFriendshipActivities = friendshipActivityRepository.findAllByInviterId(userId);
        List<FriendShipActivity> friendShipActivities = new ArrayList<>();

        for (JpaFriendshipActivityEntity jpaFriendshipActivity : jpaFriendshipActivities) {
            FriendShipActivity friendShipActivity = new FriendShipActivity(
                    jpaFriendshipActivity.getInviterId(),
                    jpaFriendshipActivity.getInviteeId(),
                    jpaFriendshipActivity.getInviterName(),
                    jpaFriendshipActivity.getInviteeName(),
                    jpaFriendshipActivity.getTimestamp(),
                    jpaFriendshipActivity.getLinkingAction());
            friendShipActivities.add(friendShipActivity);

        }

        return null;
    }


    @Override
    public void createFriendshipActivity(FriendShipActivity friendShipActivity) {
        JpaFriendshipActivityEntity jpaFriendshipActivityEntity = new JpaFriendshipActivityEntity();
        jpaFriendshipActivityEntity.setInviterId(friendShipActivity.inviterId());
        jpaFriendshipActivityEntity.setInviteeId(friendShipActivity.inviteeId());
        jpaFriendshipActivityEntity.setInviterName(friendShipActivity.inviterUserName());
        jpaFriendshipActivityEntity.setInviteeName(friendShipActivity.inviteeUserName());
        jpaFriendshipActivityEntity.setTimestamp(friendShipActivity.timestamp());
        jpaFriendshipActivityEntity.setLinkingAction(friendShipActivity.linkingAction());
        friendshipActivityRepository.save(jpaFriendshipActivityEntity);
    }
}