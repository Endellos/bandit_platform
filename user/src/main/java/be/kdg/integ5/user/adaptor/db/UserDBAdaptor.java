package be.kdg.integ5.user.adaptor.db;
import be.kdg.integ5.user.domain.*;
import be.kdg.integ5.user.port.out.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Slf4j
@Repository
public class UserDBAdaptor implements UserCreatePort, UserLoadPort, UserUpdatePort,
        FriendshipActivityCreatePort, FriendShipActivityRemovePort, FriendshipActivityLoadPort,
ShoppingActivityCreatePort, AchievementActivityCreatePort, FriendLoadPort, AchievementMinimalLoadPort, AchievementMinimalCreatePort {

    private final JpaUserRepository userRepository;
    private final FriendshipActivityRepository friendshipActivityRepository;
    private final ShoppingActivityRepository shoppingActivityRepository;
    private final AchievementActivityRepository achievementActivityRepository;
    private final AchievementMinimalRepository achievementMinimalRepository;

    public UserDBAdaptor(JpaUserRepository userRepository, FriendshipActivityRepository friendshipActivityRepository,
                         ShoppingActivityRepository shoppingActivityRepository, AchievementActivityRepository achievementActivityRepository, AchievementMinimalRepository achievementMinimalRepository) {
        this.userRepository = userRepository;
        this.friendshipActivityRepository = friendshipActivityRepository;
        this.shoppingActivityRepository = shoppingActivityRepository;
        this.achievementActivityRepository = achievementActivityRepository;
        this.achievementMinimalRepository = achievementMinimalRepository;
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

        List<Friend> friends = loadFriends(userId);

        List<JpaShoppingActivityEntity> shoppingActivity = shoppingActivityRepository.findAllByUserId(userId);
        List<UserShoppingActivity> shoppingActivities = shoppingActivity.stream()
                .map(jpaShoppingActivityEntity -> new UserShoppingActivity(
                        jpaShoppingActivityEntity.getUserId(),
                        jpaShoppingActivityEntity.getGameName(),
                        jpaShoppingActivityEntity.getDescription(),
                        jpaShoppingActivityEntity.getGenre(),
                        jpaShoppingActivityEntity.getPrice(),
                        jpaShoppingActivityEntity.getDate(),
                        jpaShoppingActivityEntity.getAgeLimit()))
                .toList();

        List<JpaAchievementActivityEntity> achievementActivity = achievementActivityRepository.findAllByUserId(userId);
        List<UserAchievementActivity> achievementActivities = achievementActivity.stream()
                .map(jpaAchievementActivityEntity -> new UserAchievementActivity(
                        jpaAchievementActivityEntity.getUserId(),
                        jpaAchievementActivityEntity.getAchievementId(),
                        jpaAchievementActivityEntity.getAchievementName(),
                        jpaAchievementActivityEntity.getGameName(),
                        jpaAchievementActivityEntity.getTimestamp(),
                        jpaAchievementActivityEntity.isLocked()))
                .toList();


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



        user.setFriends(friends);
        user.setGames(shoppingActivities);
        user.setAchievements(achievementActivities);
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
    public void createFriendshipActivity(UserFriendShipActivity userFriendShipActivity) {
        JpaFriendshipActivityEntity jpaFriendshipActivityEntity = new JpaFriendshipActivityEntity();
        jpaFriendshipActivityEntity.setInviterId(userFriendShipActivity.inviterId());
        jpaFriendshipActivityEntity.setInviteeId(userFriendShipActivity.inviteeId());
        jpaFriendshipActivityEntity.setTimestamp(userFriendShipActivity.timestamp());
        friendshipActivityRepository.save(jpaFriendshipActivityEntity);
    }



    @Override
    public void removeFriendshipActivity(UUID userId, UUID friendId) {
        friendshipActivityRepository.deleteByInviterIdAndInviteeId(userId, friendId);
    }



    @Override
    public void createShoppingActivity(String userId, UUID gameId, String gameName, String description, String genre, double price, String date, int ageLimit) {
        JpaShoppingActivityEntity jpaShoppingActivityEntity = new JpaShoppingActivityEntity();
        jpaShoppingActivityEntity.setUserId(UUID.fromString(userId));
        jpaShoppingActivityEntity.setGameName(gameName);
        jpaShoppingActivityEntity.setDescription(description);
        jpaShoppingActivityEntity.setGenre(genre);
        jpaShoppingActivityEntity.setPrice(price);
        jpaShoppingActivityEntity.setDate(LocalDateTime.parse(date));
        jpaShoppingActivityEntity.setAgeLimit(ageLimit);
        jpaShoppingActivityEntity.setGameId(gameId);
        shoppingActivityRepository.save(jpaShoppingActivityEntity);
    }



    @Override
    public void createAchievement(UUID userId, UUID achievementId, String achievementName, int points, String timestamp, String gameName, String ImageUrl) {
        JpaAchievementActivityEntity jpaAchievementActivityEntity = new JpaAchievementActivityEntity();
        jpaAchievementActivityEntity.setUserId(userId);
        jpaAchievementActivityEntity.setAchievementId(achievementId);
        jpaAchievementActivityEntity.setAchievementName(achievementName);
        jpaAchievementActivityEntity.setPoints(points);
        jpaAchievementActivityEntity.setTimestamp(LocalDateTime.parse(timestamp));
        jpaAchievementActivityEntity.setGameName(gameName);
        jpaAchievementActivityEntity.setImageUrl(ImageUrl);
        jpaAchievementActivityEntity.setGameName(gameName);
        achievementActivityRepository.save(jpaAchievementActivityEntity);
    }



    @Override
    public List<Friend> loadFriends(UUID inviterId) {
        List<JpaFriendshipActivityEntity> friendShipActivities = friendshipActivityRepository.findAllByInviterId(inviterId);

        List<Friend> friends = new ArrayList<>();

        for (JpaFriendshipActivityEntity jpaFriendshipActivity : friendShipActivities) {

            JpaUserEntity jpaUserEntity = userRepository.findById(jpaFriendshipActivity.getInviteeId())
                    .orElseThrow(() -> new NoSuchElementException("User with ID " + jpaFriendshipActivity.getInviteeId() + " not found"));

            Friend friend = new Friend();
            friend.setFriendId(jpaUserEntity.getId());
            friend.setUsername(jpaUserEntity.getUsername());
            friend.setRating(jpaUserEntity.getRating());
            friend.setCountry(jpaUserEntity.getCountry());
            friends.add(friend);
        }
        log.info("Friends: {}", friends);
        return friends;
    }

    @Override
    public Friend loadFriend(UUID friendId) {

        JpaUserEntity jpaUserEntity = userRepository.findById(friendId)
                .orElseThrow(() -> new NoSuchElementException("User with ID " + friendId + " not found"));

        Friend friend = new Friend();
        friend.setFriendId(jpaUserEntity.getId());
        friend.setUsername(jpaUserEntity.getUsername());
        friend.setRating(jpaUserEntity.getRating());
        friend.setCountry(jpaUserEntity.getCountry());
        return friend;
    }

    @Override
    public List<UserFriendShipActivity> loadFriendshipActivityById(UUID userId) {
        List<JpaFriendshipActivityEntity> jpaFriendshipActivityEntities = friendshipActivityRepository.findAllByInviterId(userId);
        List<UserFriendShipActivity> friendShipActivities = new ArrayList<>();

        for (JpaFriendshipActivityEntity jpaFriendshipActivityEntity : jpaFriendshipActivityEntities) {
          UserFriendShipActivity userFriendShipActivity = new UserFriendShipActivity(
                    jpaFriendshipActivityEntity.getInviterId(),
                    jpaFriendshipActivityEntity.getInviteeId(),
                    jpaFriendshipActivityEntity.getTimestamp()
          );
            friendShipActivities.add(userFriendShipActivity);
        }
        return friendShipActivities;
    }


    @Override
    public List<AchievementMinimal> loadAchievementMinimal(String gameName) {
        List<JpaAchievementMinimal> jpaAchievementMinimals = new ArrayList<>();
        jpaAchievementMinimals = achievementMinimalRepository.findAllByGameName(gameName);
        List<AchievementMinimal> achievementMinimals = new ArrayList<>();
        for (JpaAchievementMinimal jpaAchievementMinimal : jpaAchievementMinimals) {
            AchievementMinimal achievementMinimal = new AchievementMinimal();
            achievementMinimal.setId(jpaAchievementMinimal.getId());
            achievementMinimal.setName(jpaAchievementMinimal.getName());
            achievementMinimal.setGameName(jpaAchievementMinimal.getGameName());
            achievementMinimal.setPoints(jpaAchievementMinimal.getPoints());
            achievementMinimals.add(achievementMinimal);
        }
        return achievementMinimals;
    }
}