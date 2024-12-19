package be.kdg.integ5.store.adaptor.out.db;

import be.kdg.integ5.store.domain.Genre;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Setter
@Getter
@Table(name = "jpa_game")
public class JpaGameEntity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    private UUID id;

    @Column(name = "name", unique = true)
    private String name;

    @Column(name = "description")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "genre")
    private Genre genre;

    @Column(name = "price")
    private double price;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Column(name = "rating")
    private double rating;

    @Column(name = "age_limit")
    private int ageLimit;

    @Column(name = "url")
    private String url;


}
