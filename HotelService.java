import java.time.LocalDate;
import java.util.*;

public class HotelService {
    private List<Room> rooms = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    private final String ADMIN_USER = "admin";
    private final String ADMIN_PASS = "1234";

    public HotelService() {
        rooms.add(new Room(101, "Single", 1500));
        rooms.add(new Room(102, "Single", 1600));
        rooms.add(new Room(201, "Double", 2500));
        rooms.add(new Room(301, "Suite", 4000));
    }

    // ✅ Date validation
    public boolean isValidBookingDates(LocalDate in, LocalDate out) {
        if (in.isBefore(LocalDate.now())) {
            System.out.println("Check-in cannot be in the past!");
            return false;
        }
        if (!out.isAfter(in)) {
            System.out.println("Check-out must be after check-in!");
            return false;
        }
        return true;
    }

    // ✅ Show rooms by category
    public void showRoomsByCategory(String category) {
        for (Room r : rooms) {
            if (r.getCategory().equalsIgnoreCase(category) && r.isAvailable()) {
                System.out.println(r.getRoomNumber() + " - ₹" + r.getPricePerNight());
            }
        }
    }

    // ✅ Search rooms by price
    public void searchRoomsByPrice(double maxPrice) {
        for (Room r : rooms) {
            if (r.getPricePerNight() <= maxPrice && r.isAvailable()) {
                System.out.println(r.getRoomNumber() + " - " + r.getCategory() +
                        " - ₹" + r.getPricePerNight());
            }
        }
    }

    // ✅ Book room
    public void bookRoom(String name, String phone, int roomNo, LocalDate in, LocalDate out) {
        if (!isValidBookingDates(in, out)) return;

        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNo && r.isAvailable()) {
                Customer c = new Customer(name, phone);
                Reservation res = new Reservation(c, r, in, out);
                reservations.add(res);
                r.bookRoom();
                res.displayReservation();
                generateReceipt(res);
                return;
            }
        }
        System.out.println("Room unavailable!");
    }

    // ✅ Receipt
    public void generateReceipt(Reservation r) {
        System.out.println("\n=========== HOTEL RECEIPT ===========");
        System.out.println("Customer Name : " + r.getCustomer().getName());
        System.out.println("Phone         : " + r.getCustomer().getPhone());
        System.out.println("Room No       : " + r.getRoom().getRoomNumber());
        System.out.println("Category      : " + r.getRoom().getCategory());
        System.out.println("Price/Night   : ₹" + r.getRoom().getPricePerNight());
        System.out.println("Days          : " + r.getTotalDays());
        System.out.println("-------------------------------------");
        System.out.println("TOTAL AMOUNT  : ₹" + r.calculateBill());
        System.out.println("=====================================");
    }

    // ✅ Admin login
    public boolean adminLogin(String u, String p) {
        return u.equals(ADMIN_USER) && p.equals(ADMIN_PASS);
    }

    public void addRoom(int no, String cat, double price) {
        rooms.add(new Room(no, cat, price));
        System.out.println("Room added.");
    }

    public void viewAllReservations() {
        for (Reservation r : reservations) {
            r.displayReservation();
        }
    }
}
