package be.kdg.integ5.user.port.out;

import java.util.UUID;

public interface ShoppingActivityCreatePort {
    void createShoppingActivity(String userId, UUID gameId, String gameName, String description, String genre, double price, String date, int ageLimit);
}
