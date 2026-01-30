import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HotelService hotel = new HotelService();

        while (true) {
            System.out.println("\n🏨 HOTEL SYSTEM");
            System.out.println("1. Book Room");
            System.out.println("2. Search Rooms by Price");
            System.out.println("3. Admin Panel");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Category (Single/Double/Suite): ");
                    String cat = sc.nextLine();
                    hotel.showRoomsByCategory(cat);

                    System.out.print("Room No: ");
                    int roomNo = sc.nextInt();

                    System.out.print("Check-in (YYYY-MM-DD): ");
                    LocalDate in = LocalDate.parse(sc.next());
                    System.out.print("Check-out (YYYY-MM-DD): ");
                    LocalDate out = LocalDate.parse(sc.next());

                    hotel.bookRoom(name, phone, roomNo, in, out);
                    break;

                case 2:
                    System.out.print("Max price: ");
                    double price = sc.nextDouble();
                    hotel.searchRoomsByPrice(price);
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Admin username: ");
                    String u = sc.nextLine();
                    System.out.print("Password: ");
                    String p = sc.nextLine();

                    if (hotel.adminLogin(u, p)) {
                        System.out.println("1. Add Room\n2. View Reservations");
                        int a = sc.nextInt();

                        if (a == 1) {
                            System.out.print("Room No: ");
                            int rn = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Category: ");
                            String c = sc.nextLine();
                            System.out.print("Price: ");
                            double pr = sc.nextDouble();
                            hotel.addRoom(rn, c, pr);
                        } else if (a == 2) {
                            hotel.viewAllReservations();
                        }
                    } else {
                        System.out.println("Wrong credentials!");
                    }
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    return;
            }
        }
    }
}
