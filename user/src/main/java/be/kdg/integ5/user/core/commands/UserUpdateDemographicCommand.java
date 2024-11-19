package be.kdg.integ5.user.core.commands;
import be.kdg.integ5.user.domain.Gender;
import java.time.LocalDate;

public record UserUpdateDemographicCommand(
        String userId,
        String country,
        LocalDate birthDate,
        Gender gender) {
}