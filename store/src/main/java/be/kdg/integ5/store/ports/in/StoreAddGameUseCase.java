package be.kdg.integ5.store.ports.in;



import be.kdg.integ5.store.commands.AddGameCommand;

import java.util.UUID;

public interface StoreAddGameUseCase {
    void saveGameMetaData(AddGameCommand command);
    void saveGameJarFile(UUID gameId, String absolutePath);
}