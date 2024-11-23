package be.kdg.integ5.user.adaptor.db;

import be.kdg.integ5.user.domain.*;
import be.kdg.integ5.user.port.out.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Repository
public class UserDBAdaptor implements UserCreatePort, UserLoadPort, UserUpdatePort,
        FriendshipActivityCreatePort, FriendshipActivityDeletePort, FriendshipActivityLoadPort, FriendShipActivityRemovePort,
ShoppingActivityCreatePort, AchievementCreatePort {

    private final JpaUserRepository userRepository;
    private final FriendshipActivityRepository friendshipActivityRepository;
    private final ShoppingActivityRepository shoppingActivityRepository;
    private final AchievementActivityRepository achievementActivityRepository;

    public UserDBAdaptor(JpaUserRepository userRepository, FriendshipActivityRepository friendshipActivityRepository, ShoppingActivityRepository shoppingActivityRepository, AchievementActivityRepository achievementActivityRepository) {
        this.userRepository = userRepository;
        this.friendshipActivityRepository = friendshipActivityRepository;
        this.shoppingActivityRepository = shoppingActivityRepository;
        this.achievementActivityRepository = achievementActivityRepository;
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

        List<JpaFriendshipActivityEntity> latestActivities = friendshipActivityRepository.findAllByUserId(userId);

        User user = userRepository.findById(userId)
                .map(jpaUserEntity -> {
                    User user1 = new User();
                    user1.setFirstName(jpaUserEntity.getFirstName());
                    user1.setLastName(jpaUserEntity.getLastName());
                    user1.setUserId(jpaUserEntity.getId());
                    user1.setEmail(jpaUserEntity.getEmail());
                    user1.setCountry(jpaUserEntity.getCountry());
                    user1.setBirthDate(jpaUserEntity.getBirthDate());
                    user1.setRating(jpaUserEntity.getRating());
                    user1.setGamesLost(jpaUserEntity.getGamesLost());
                    user1.setGamesWon(jpaUserEntity.getGamesWon());
                    user1.setGender(jpaUserEntity.getGender());
                    user1.setUsername(jpaUserEntity.getUsername());
                    return user1;
                })
                .orElseThrow(() -> new NoSuchElementException("User with ID " + userId + " not found"));

        user.getFriendIds().addAll(latestActivities.stream()
                .map(JpaFriendshipActivityEntity::getFriendId)
                .toList());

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
//        List<JpaFriendshipActivityEntity> jpaFriendshipActivities = friendshipActivityRepository.findAllByInviterId(userId);
//        List<FriendShipActivity> friendShipActivities = new ArrayList<>();
//
//        for (JpaFriendshipActivityEntity jpaFriendshipActivity : jpaFriendshipActivities) {
//            FriendShipActivity friendShipActivity = new FriendShipActivity(
//                    jpaFriendshipActivity.getInviterId(),
//                    jpaFriendshipActivity.getInviteeId(),
//                    jpaFriendshipActivity.getInviterName(),
//                    jpaFriendshipActivity.getInviteeName(),
//                    jpaFriendshipActivity.getTimestamp(),
//                    jpaFriendshipActivity.getLinkingAction());
//            friendShipActivities.add(friendShipActivity);
//
//        }

        return null;
    }


    @Override
    public void createFriendshipActivity(FriendShipActivity friendShipActivity) {
        JpaFriendshipActivityEntity jpaFriendshipActivityEntity = new JpaFriendshipActivityEntity();
        jpaFriendshipActivityEntity.setUserId(friendShipActivity.inviterId());
        jpaFriendshipActivityEntity.setFriendId(friendShipActivity.inviteeId());
        jpaFriendshipActivityEntity.setTimestamp(friendShipActivity.timestamp());
        friendshipActivityRepository.save(jpaFriendshipActivityEntity);
    }

    @Override
    public void removeFriendshipActivity(UUID userId, UUID friendId) {
        friendshipActivityRepository.deleteByUserIdAndFriendId(userId, friendId);
    }

    @Override
    public void createShoppingActivity(String userId, UUID gameId, String gameName, String description, String genre, double price, String date, int ageLimit) {
        JpaShoppingActivity jpaShoppingActivity = new JpaShoppingActivity();
        jpaShoppingActivity.setUserId(UUID.fromString(userId));
        jpaShoppingActivity.setGameName(gameName);
        jpaShoppingActivity.setDescription(description);
        jpaShoppingActivity.setGenre(genre);
        jpaShoppingActivity.setPrice(price);
        jpaShoppingActivity.setDate(LocalDateTime.parse(date));
        jpaShoppingActivity.setAgeLimit(ageLimit);
        jpaShoppingActivity.setGameId(gameId);
        shoppingActivityRepository.save(jpaShoppingActivity);
    }

    @Override
    public void createAchievement(String userId, String achievementId, String achievementName, int points, String timestamp) {
        JpaAchievementActivity jpaAchievementActivity = new JpaAchievementActivity();
        jpaAchievementActivity.setUserId(UUID.fromString(userId));
        jpaAchievementActivity.setAchievementId(UUID.fromString(achievementId));
        jpaAchievementActivity.setAchievementName(achievementName);
        jpaAchievementActivity.setPoints(points);
        jpaAchievementActivity.setTimestamp(LocalDateTime.parse(timestamp));
        achievementActivityRepository.save(jpaAchievementActivity);
    }
}