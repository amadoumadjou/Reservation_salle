package dao;
import java.util.List;
import model.Room;
public interface RoomDao {
     void addRoom(Room room);
    Room getRoomById(int id);
    List<Room> getAllRooms();
}
