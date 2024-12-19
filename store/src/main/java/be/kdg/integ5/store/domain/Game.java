package be.kdg.integ5.store.domain;

import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Game {
    private UUID id;
    private String name;
    private String description;
    private Genre genre;
    private double price;
    private LocalDate releaseDate;
    private double rating;
    private int ageLimit;
    private String url;
}
