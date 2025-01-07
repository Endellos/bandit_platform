package be.kdg.integ5.store.ports.in;

import java.util.UUID;

public interface LoadGameUUIDUsingTheGameNameUseCase {
    UUID loadGameUUID(String gameName);
}
