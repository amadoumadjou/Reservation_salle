package dao;
import java.util.List;
import model.Reservation;
public interface ReservationDao {
     void addReservation(Reservation reservation);
    List<Reservation> getReservations();
}
