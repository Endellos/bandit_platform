package be.kdg.integ5.user.domain;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import java.time.LocalDate;
import java.util.UUID;
@ToString
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Friend {

    private UUID userId;
    private String username;
    private Gender gender;
    private String email;
    private String firstName;
    private String lastName;
    private double rating;
    private LocalDate birthDate;
    private String country;
}