package be.kdg.integ5.achievement.domain;

import be.kdg.integ5.achievement.domain.GameResult;
import java.time.LocalDateTime;
import java.util.UUID;

public record UserGameActivity(
        UUID id,
        UUID userId,
        UUID gameId,
        LocalDateTime activityDate,
        GameResult gameResult,
        int numberOfMoves,
        int duration
) {}
