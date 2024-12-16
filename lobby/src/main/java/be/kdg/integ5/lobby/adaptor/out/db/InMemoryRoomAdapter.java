package be.kdg.integ5.lobby.adaptor.out.db;

import be.kdg.integ5.lobby.domain.Room;
import be.kdg.integ5.lobby.ports.out.RoomPort;
import org.springframework.stereotype.Component;

import java.util.List;

import java.util.ArrayList;
import java.util.UUID;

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
    public void removeRoom(UUID roomId) {
        rooms.removeIf(room -> room.getRoomId().equals(roomId));
    }

    @Override
    public Room findRoomById(UUID roomId) {
        return rooms.stream()
                .filter(room -> room.getRoomId().equals(roomId))
                .findFirst()
                .orElse(null);
    }
}

