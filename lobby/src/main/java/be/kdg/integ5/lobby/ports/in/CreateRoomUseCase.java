package be.kdg.integ5.lobby.ports.in;

import be.kdg.integ5.lobby.commands.MakeRoomCommand;

public interface CreateRoomUseCase {
    void createRoom(MakeRoomCommand makeRoomCommand);
}
