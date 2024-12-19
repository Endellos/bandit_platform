package be.kdg.integ5.store.commands;
import java.time.LocalDate;

public record AddGameCommand(
        String name,
        String description,
        String genre,
        double price,
        LocalDate releaseDate,
        double rating,
        int ageLimit,
        String url
) {}
