package be.kdg.integ5.store.ports.out;
import be.kdg.integ5.common.events.sharedKernel.UserBoughtGameEvent;
public interface GameWasBoughtPublishPort {
    void publishGameWasBought(UserBoughtGameEvent event);
}
