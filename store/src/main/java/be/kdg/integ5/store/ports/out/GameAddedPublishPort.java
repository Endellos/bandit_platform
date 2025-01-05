package be.kdg.integ5.store.ports.out;

import be.kdg.integ5.common.events.GameWasAddedEvent;

public interface GameAddedPublishPort {
    void publishGameAddedEvent(final GameWasAddedEvent event);
    void publishGameAddedForAchievementBC(final GameWasAddedEvent event);
}
