package dao;
import dao.ReservationDao;
import model.Reservation;
import java.util.ArrayList;
import java.util.List;

public class ReservationDaoImpl implements ReservationDao {

    private List<Reservation> reservations = new ArrayList<>();

    @Override
    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    @Override
    public List<Reservation> getReservations() {
        return reservations;
    }
}

