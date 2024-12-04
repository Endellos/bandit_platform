package be.kdg.integ5.user.port.out;
import java.util.List;

public interface GetAchievementForEachGameQueryUsingPublisherPort {
    void getAllRawGameAchievementQuery(final List<String> games);
}
