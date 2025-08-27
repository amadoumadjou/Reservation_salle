package projet1;
import dao.ReservationDao;
import dao.ReservationDaoImpl;
import dao.RoomDao;
import dao.RoomDaoImpl;
import dao.UserDao;
import dao.UserDaoImpl;
import java.time.LocalDate;
import model.Reservation;
import model.Room;
import model.User;
public class Projet1 {
    public static void main(String[] args) {
        // Création des DAO
        UserDao userDao = new UserDaoImpl();
        RoomDao roomDao = new RoomDaoImpl();
        ReservationDao reservationDao = new ReservationDaoImpl();
        
        // Exemple d'utilisation
        User u1 = new User(1, "Amadou", "amadou13@gmail.com");
        userDao.addUser(u1);

        Room r1 = new Room(1, "Salle 101", 100);
        roomDao.addRoom(r1);

        Reservation res = new Reservation(1, u1, r1, LocalDate.of(2025, 10, 10));
        reservationDao.addReservation(res);

        System.out.println("Utilisateurs: " + userDao.getAllUsers());
        System.out.println("Salles: " + roomDao.getAllRooms());
        System.out.println("Réservations: " + reservationDao.getReservations());
    } 
}
