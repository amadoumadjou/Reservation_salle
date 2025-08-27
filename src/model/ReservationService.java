package model;
import dao.ReservationDao;
import dao.RoomDao;
import dao.UserDao;
import java.time.LocalDate;

public class ReservationService {
    private UserDao userDao;
    private RoomDao roomDao;
    private ReservationDao reservationDao;

    public ReservationService(UserDao userDao, RoomDao roomDao, ReservationDao reservationDao) {
        this.userDao = userDao;
        this.roomDao = roomDao;
        this.reservationDao = reservationDao;
    }

    public void reserverSalle(int reservationId, int userId, int roomId, LocalDate date) {
        User user = userDao.getUserById(userId);
        Room room = roomDao.getRoomById(roomId);

        if (user == null || room == null) {
            System.out.println("Erreur : utilisateur ou salle introuvable !");
            return;
        }

        Reservation reservation = new Reservation(reservationId, user, room, date);
        reservationDao.addReservation(reservation);
        System.out.println("Réservation effectuée : "+ reservation);
    }
}
