package be.kdg.integ5.user.port.out;

import be.kdg.integ5.user.domain.UserShoppingActivity;

import java.util.List;
import java.util.UUID;

public interface ShoppingActivityLoadPort {
    List<UserShoppingActivity> loadShoppingActivities(UUID userId);
}
