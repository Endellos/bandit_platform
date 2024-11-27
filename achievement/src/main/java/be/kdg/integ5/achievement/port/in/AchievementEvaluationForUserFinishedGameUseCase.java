package be.kdg.integ5.achievement.port.in;
import be.kdg.integ5.common.events.sharedKernel.GameTerminatedEvent;
public interface AchievementEvaluationForUserFinishedGameUseCase {
    void evaluateUserAchievements(GameTerminatedEvent event) throws Exception;
}

// the game is over
// gam bc sends the game over for user event to this achievement bc
// achievement bc loads all the achievemnts for that game
// it also needs the event for game termination for user
// it checks the event and sees if the user has won or not and calculates the user current achievement status and the achievement criteria
// if user has not won, it does nothing
// if user has won, it checks the user's current achievement status and the achievement criteria
// then sends an event to the user buonded context because the user bc is interested in the new achievements because it wants to show them on the user profile
