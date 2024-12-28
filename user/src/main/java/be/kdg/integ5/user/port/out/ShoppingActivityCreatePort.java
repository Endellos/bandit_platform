package be.kdg.integ5.user.port.out;

import java.time.LocalDateTime;
import java.util.UUID;

public interface ShoppingActivityCreatePort {
    void createShoppingActivity(UUID userId, UUID gameId, String gameName, String description, String genre, double price, LocalDateTime date, int ageLimit);
}
