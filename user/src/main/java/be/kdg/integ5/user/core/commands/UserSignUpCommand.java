package be.kdg.integ5.user.core.commands;

public record UserSignUpCommand(
        String userId,
        String username,
        String email,
        String firstName,
        String lastName
) {}
