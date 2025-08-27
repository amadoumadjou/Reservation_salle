package model;
import java.time.LocalDate;

public class Reservation {
    private int id;
    private User user;
    private Room room;
    private LocalDate date;

    public Reservation(int id, User user, Room room, LocalDate date) {
        this.id = id;
        this.user = user;
        this.room = room;
        this.date = date;
    }

    // Getters
    public int getId() { return id; }
    public User getUser() { return user; }
    public Room getRoom() { return room; }
    public LocalDate getDate() { return date; }

    @Override
    public String toString() {
        return "Reservation{id=" + id + ", user=" + user.getName() +
                ", room=" + room.getName() + ", date=" + date + "}";
    }
}

