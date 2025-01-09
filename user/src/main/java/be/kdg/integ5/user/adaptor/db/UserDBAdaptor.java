package be.kdg.integ5.user.adaptor.db;
import be.kdg.integ5.common.events.sharedKernel.Achievement;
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
ShoppingActivityCreatePort, AchievementActivityCreatePort, FriendLoadPort, AchievementMinimalLoadPort, AchievementMinimalCreatePort, ShoppingActivityLoadPort {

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
        List<UserAchievementActivity> achievementActivity = loadUserAchievements(userId);
        List<UserShoppingActivity> userGames = loadUserGames(userId);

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
        user.setGames(userGames);
        user.setAchievements(achievementActivity);
        return user;
    }

    @Override
    public User loadUser(String username) {
        JpaUserEntity jpaUserEntity = userRepository.findByUsername(username)
                .orElseThrow(() -> new NoSuchElementException("User with username " + username + " not found"));

        List<Friend> friends = loadFriends(jpaUserEntity.getId());
        List<UserAchievementActivity> achievementActivity = loadUserAchievements(jpaUserEntity.getId());
        List<UserShoppingActivity> userGames = loadUserGames(jpaUserEntity.getId());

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
        user.setFriends(friends);
        user.setGames(userGames);
        user.setAchievements(achievementActivity);
        return user;
    }


    @Override
    public void updateDemographicData(UUID userId, String country, LocalDate birth, String gender) {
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
    public void createShoppingActivity(UUID userId, UUID gameId, String gameName, String description, String genre, double price, LocalDateTime date, int ageLimit) {
        JpaShoppingActivityEntity jpaShoppingActivityEntity = new JpaShoppingActivityEntity();
        jpaShoppingActivityEntity.setUserId(userId);
        jpaShoppingActivityEntity.setGameName(gameName);
        jpaShoppingActivityEntity.setDescription(description);
        jpaShoppingActivityEntity.setGenre(genre);
        jpaShoppingActivityEntity.setPrice(price);
        jpaShoppingActivityEntity.setDate(date);
        jpaShoppingActivityEntity.setAgeLimit(ageLimit);
        jpaShoppingActivityEntity.setGameId(gameId);
        shoppingActivityRepository.save(jpaShoppingActivityEntity);
    }



    @Override
    public void createAchievementForUser(UUID userId, UUID achievementId, String achievementName, int points, String timestamp, String gameName) {
        // log the class and the function name and the event
        System.out.println("Class: " + this.getClass().getName());
        System.out.println("Function: " + Thread.currentThread().getStackTrace()[1].getMethodName());


        JpaAchievementActivityEntity jpaAchievementActivityEntity = new JpaAchievementActivityEntity();

        jpaAchievementActivityEntity.setUserId(userId);
        jpaAchievementActivityEntity.setAchievementId(achievementId);
        jpaAchievementActivityEntity.setAchievementName(achievementName);
        jpaAchievementActivityEntity.setPoints(points);
        jpaAchievementActivityEntity.setTimestamp(LocalDateTime.parse(timestamp));
        jpaAchievementActivityEntity.setGameName(gameName);
        jpaAchievementActivityEntity.setGameName(gameName);
        jpaAchievementActivityEntity.setImageUrl("https://www.pixels.com");// this is just a placeholder for this project scope
//        jpaAchievementActivityEntity.setLocked(false);
        achievementActivityRepository.save(jpaAchievementActivityEntity);
    }



    @Override
    public List<Friend> loadFriends(UUID inviterId) {
        List<JpaFriendshipActivityEntity> friendShipActivities = friendshipActivityRepository.findAllByInviterId(inviterId);

        List<Friend> friends = new ArrayList<>();

        for (JpaFriendshipActivityEntity jpaFriendshipActivity : friendShipActivities) {

            List<JpaShoppingActivityEntity> games = shoppingActivityRepository.findAllByUserId(jpaFriendshipActivity.getInviteeId());
            List<UserShoppingActivity> games2 = new ArrayList<>();
            for (JpaShoppingActivityEntity game : games){
                UserShoppingActivity usa = new UserShoppingActivity();
                usa.setAgeLimit(game.getAgeLimit());
                usa.setUserId(game.getUserId());
                usa.setGameName(game.getGameName());
                usa.setDescription(game.getDescription());
                usa.setDate(game.getDate());
                usa.setGenre(game.getGenre());
                usa.setPrice(game.getPrice());
                games2.add(usa);
            }

            JpaUserEntity jpaUserEntity = userRepository.findById(jpaFriendshipActivity.getInviteeId())
                    .orElseThrow(() -> new NoSuchElementException("User with ID " + jpaFriendshipActivity.getInviteeId() + " not found"));

            Friend friend = new Friend();
            friend.setFriendId(jpaUserEntity.getId());
            friend.setUsername(jpaUserEntity.getUsername());
            friend.setRating(jpaUserEntity.getRating());
            friend.setCountry(jpaUserEntity.getCountry());
            friends.add(friend);
            friend.setGames(games2);
        }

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
    public List<UserAchievementProjection> loadAchievementMinimal(String gameName) {
        List<JpaAchievementMinimal> jpaAchievementMinimals = new ArrayList<>();
        jpaAchievementMinimals = achievementMinimalRepository.findAllByGameName(gameName);
        List<UserAchievementProjection> userAchievementProjections = new ArrayList<>();
        for (JpaAchievementMinimal jpaAchievementMinimal : jpaAchievementMinimals) {
            UserAchievementProjection userAchievementProjection = new UserAchievementProjection();
            userAchievementProjection.setId(jpaAchievementMinimal.getId());
            userAchievementProjection.setName(jpaAchievementMinimal.getName());
            userAchievementProjection.setGameName(jpaAchievementMinimal.getGameName());
            userAchievementProjection.setPoints(jpaAchievementMinimal.getPoints());
            userAchievementProjections.add(userAchievementProjection);
        }
        return userAchievementProjections;
    }

    private List<UserAchievementActivity> loadUserAchievements(UUID userId) {
        List<JpaAchievementActivityEntity> achievementActivity = achievementActivityRepository.findAllByUserId(userId);

        return achievementActivity.stream()
                .map(jpaAchievementActivityEntity -> new UserAchievementActivity(
                        jpaAchievementActivityEntity.getUserId(),
                        jpaAchievementActivityEntity.getAchievementId(),
                        jpaAchievementActivityEntity.getAchievementName(),
                        jpaAchievementActivityEntity.getGameName(),
                        jpaAchievementActivityEntity.getTimestamp(),
                        jpaAchievementActivityEntity.isLocked()))
                .toList();

    }

    private List<UserShoppingActivity> loadUserGames(UUID userId){
        List<JpaShoppingActivityEntity> shoppingActivity = shoppingActivityRepository.findAllByUserId(userId);

        return shoppingActivity.stream()
                .map(jpaShoppingActivityEntity -> new UserShoppingActivity(
                        jpaShoppingActivityEntity.getUserId(),
                        jpaShoppingActivityEntity.getGameId(),
                        jpaShoppingActivityEntity.getGameName(),
                        jpaShoppingActivityEntity.getDescription(),
                        jpaShoppingActivityEntity.getGenre(),
                        jpaShoppingActivityEntity.getPrice(),
                        jpaShoppingActivityEntity.getDate(),
                        jpaShoppingActivityEntity.getAgeLimit()))
                .toList();
    }

    @Override
    public List<UserShoppingActivity> loadShoppingActivities(UUID userId) {
        List<JpaShoppingActivityEntity> shoppingActivity = shoppingActivityRepository.findAllByUserId(userId);

        return shoppingActivity.stream()
                .map(jpaShoppingActivityEntity -> new UserShoppingActivity(
                        jpaShoppingActivityEntity.getUserId(),
                        jpaShoppingActivityEntity.getGameId(),
                        jpaShoppingActivityEntity.getGameName(),
                        jpaShoppingActivityEntity.getDescription(),
                        jpaShoppingActivityEntity.getGenre(),
                        jpaShoppingActivityEntity.getPrice(),
                        jpaShoppingActivityEntity.getDate(),
                        jpaShoppingActivityEntity.getAgeLimit()))
                .toList();
    }

    @Override
    public void createAchievementMinimal(Achievement achievement) {
        JpaAchievementMinimal jpaAchievementMinimal = new JpaAchievementMinimal();
        jpaAchievementMinimal.setId(achievement.getAchievementId());
        jpaAchievementMinimal.setName(achievement.getName());
        jpaAchievementMinimal.setGameName(achievement.getGameName());
        jpaAchievementMinimal.setPoints(5);
        jpaAchievementMinimal.setDescription(achievement.getDescription());
        achievementMinimalRepository.save(jpaAchievementMinimal);
    }
}