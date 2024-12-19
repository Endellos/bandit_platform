package be.kdg.integ5.common.events.sharedKernel;
import java.time.LocalDate;
public record UserRegisteredEvent(
        String userId,
        String username,
        String firstName,
        String lastName,
        String country,
        String gender,
        LocalDate birthDate) {}