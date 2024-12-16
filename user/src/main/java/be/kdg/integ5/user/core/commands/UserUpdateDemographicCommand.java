package be.kdg.integ5.user.core.commands;
import java.time.LocalDate;

public record UserUpdateDemographicCommand(
        String userId,
        String country,
        LocalDate birthDate,
        String gender) {
}