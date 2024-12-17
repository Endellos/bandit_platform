package be.kdg.integ5.lobby.ports.out;

import be.kdg.integ5.lobby.domain.Room;

import java.util.List;
import java.util.UUID;

public interface RoomPort {

    List<Room> getRooms();

    void addRoom(Room room);

    void removeRoom(UUID roomId);
     Room findRoomById(UUID roomId);

}
