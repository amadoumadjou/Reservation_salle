package dao;
import java.util.List;
import model.User;
public interface UserDao {
    void addUser(User user);
    User getUserById(int id);
    List<User> getAllUsers();
}
