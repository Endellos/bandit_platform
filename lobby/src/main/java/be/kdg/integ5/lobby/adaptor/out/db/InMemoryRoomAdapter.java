package be.kdg.integ5.lobby.adaptor.out.db;

import be.kdg.integ5.lobby.doamin.Room;
import be.kdg.integ5.lobby.ports.out.RoomPort;
import org.springframework.stereotype.Component;

import java.util.List;

import java.util.ArrayList;

@Component
public class InMemoryRoomAdapter implements RoomPort {

    // Static instance to enforce the Singleton pattern
    private static final InMemoryRoomAdapter INSTANCE = new InMemoryRoomAdapter();

    // In-memory database
    private final List<Room> rooms;

    // Private constructor to prevent external instantiation
    private InMemoryRoomAdapter() {
        this.rooms = new ArrayList<>();
    }

    // Public method to get the singleton instance
    public static InMemoryRoomAdapter getInstance() {
        return INSTANCE;
    }

    @Override
    public List<Room> getRooms() {
        return rooms;
    }


    @Override
    public void addRoom(Room room) {
        rooms.add(room);
    }

    @Override
    public void removeRoom(Room room) {
        rooms.remove(room);
    }

    @Override
    public Room findRoomById(String roomId) {
        return rooms.stream()
                .filter(room -> room.getRoomId().equals(roomId))
                .findFirst()
                .orElse(null);
    }
}

