package be.kdg.integ5.store.adaptor.out.db.dtos;
import be.kdg.integ5.store.domain.Genre;
import lombok.Data;
import java.time.LocalDate;
import java.util.UUID;
@Data
public class GameDto {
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