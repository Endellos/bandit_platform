package be.kdg.integ5.achievement.domain;
import java.time.LocalDateTime;
import java.util.UUID;
public record UserTerminatedGameActivity(
        UUID id,
        UUID userId,
        UUID gameId,
        LocalDateTime activityDate,
        GameResult gameResult,
        int numberOfMoves,
        int duration
) {}