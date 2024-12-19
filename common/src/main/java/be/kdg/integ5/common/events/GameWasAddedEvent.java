package be.kdg.integ5.common.events;
import java.time.LocalDate;
import java.util.UUID;

public record GameWasAddedEvent(
        UUID id,
        String name,
        String description,
        String genre,
        double price,
        LocalDate releaseDate,
        double rating,
        int ageLimit,
        String url
) {
}
