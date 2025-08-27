package dao;
import dao.RoomDao;
import model.Room;
import java.util.ArrayList;
import java.util.List;

import java.util.List;

public class RoomDaoImpl implements RoomDao {

    private List<Room> rooms = new ArrayList<>();

    @Override
    public void addRoom(Room room) {
        rooms.add(room);
    }

    @Override
    public Room getRoomById(int id) {
        return rooms.stream()
                    .filter(r -> r.getId() == id)
                    .findFirst()
                    .orElse(null);
    }

    @Override
    public List<Room> getAllRooms() {
        return rooms;
    }
}

