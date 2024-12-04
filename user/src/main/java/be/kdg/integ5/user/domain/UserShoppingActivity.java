package be.kdg.integ5.user.domain;
import java.time.LocalDateTime;
import java.util.UUID;
public record UserShoppingActivity(
        UUID userId,
        String gameName,
        String description,
        String genre,
        double price,
        LocalDateTime date,
        int ageLimit){}