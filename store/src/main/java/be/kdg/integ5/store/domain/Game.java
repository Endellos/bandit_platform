package be.kdg.integ5.store.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Game {
    private UUID id;
    private String name;
    private String description;
    private Genre genre;
    private double price;
    private LocalDate releaseDate;
    private double rating;
    private int ageLimit;
}
