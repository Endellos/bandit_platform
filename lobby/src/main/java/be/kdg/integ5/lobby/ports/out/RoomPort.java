package be.kdg.integ5.lobby.ports.out;

import be.kdg.integ5.lobby.doamin.Room;

import java.util.List;

public interface RoomPort {

    List<Room> getRooms();

    void addRoom(Room room);

    void removeRoom(Room room);
     Room findRoomById(String roomId);
}
