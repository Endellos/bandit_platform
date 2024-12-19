package be.kdg.integ5.common.events;
import java.time.LocalDate;

public record GameWasAddedEvent(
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
