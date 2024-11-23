package be.kdg.integ5.user.core;

import be.kdg.integ5.common.events.sharedKernel.UserBoughtGameEvent;
import be.kdg.integ5.user.port.in.UserBoughtNewGameUseCase;
import be.kdg.integ5.user.port.out.ShoppingActivityCreatePort;
import org.springframework.stereotype.Service;

@Service
public class DefaultUserBoughtNewGameUseCase implements UserBoughtNewGameUseCase {

    private final ShoppingActivityCreatePort shoppingActivityCreatePort;

    public DefaultUserBoughtNewGameUseCase(ShoppingActivityCreatePort shoppingActivityCreatePort) {
        this.shoppingActivityCreatePort = shoppingActivityCreatePort;
    }


    @Override
    public void boughtThisGame(UserBoughtGameEvent event) {
        shoppingActivityCreatePort.createShoppingActivity(event.userId().toString(), event.gameId(), event.gameName(), event.description(),
                event.genre(), event.price(), event.date().toString(), event.ageLimit());

    }
}
