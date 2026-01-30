import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reservation {
    private Customer customer;
    private Room room;
    private LocalDate checkIn;
    private LocalDate checkOut;

    public Reservation(Customer customer, Room room, LocalDate checkIn, LocalDate checkOut) {
        this.customer = customer;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public Customer getCustomer() { return customer; }
    public Room getRoom() { return room; }

    public long getTotalDays() {
        return ChronoUnit.DAYS.between(checkIn, checkOut);
    }

    public double calculateBill() {
        return getTotalDays() * room.getPricePerNight();
    }

    public void displayReservation() {
        System.out.println("\n--- Reservation Details ---");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Room: " + room.getRoomNumber() + " (" + room.getCategory() + ")");
        System.out.println("Check-in: " + checkIn);
        System.out.println("Check-out: " + checkOut);
        System.out.println("Days: " + getTotalDays());
        System.out.println("Total Bill: ₹" + calculateBill());
    }
}
