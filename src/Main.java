import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Hotel hotel = new Hotel("CITY PALACE");

        hotel.addRoom(new Room(101, "Single", 55.0));
        hotel.addRoom(new Room(102, "Double", 95.0));
        hotel.addRoom(new Room(103, "Deluxe", 125.0));

        int choice;

        do {
            System.out.println("=====================================");
            System.out.println("            CITY PALACE");
            System.out.println("   HOTEL BOOKING MANAGEMENT SYSTEM");
            System.out.println("=====================================");
            System.out.println("1. Display Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Display Bookings");
            System.out.println("4. Total Payment");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    hotel.displayRooms();
                    break;

                case 2:
                    System.out.print("Enter Customer ID: ");
                    int customerId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = scanner.nextLine();

                    Customer customer = new Customer(customerId, name, email, phone);

                    hotel.displayRooms();

                    System.out.print("Enter Room Number: ");
                    int roomNumber = scanner.nextInt();

                    Room selectedRoom = null;

                    for (Room room : hotel.getRooms()) {
                        if (room.getRoomNumber() == roomNumber && room.isAvailable()) {
                            selectedRoom = room;
                            break;
                        }
                    }

                    if (selectedRoom == null) {
                        System.out.println("Room is not available.");
                        break;
                    }

                    System.out.print("Enter Check-in Year: ");
                    int inYear = scanner.nextInt();
                    System.out.print("Enter Check-in Month: ");
                    int inMonth = scanner.nextInt();
                    System.out.print("Enter Check-in Day: ");
                    int inDay = scanner.nextInt();
                    LocalDate checkIn = LocalDate.of(inYear, inMonth, inDay);

                    System.out.print("Enter Check-out Year: ");
                    int outYear = scanner.nextInt();
                    System.out.print("Enter Check-out Month: ");
                    int outMonth = scanner.nextInt();
                    System.out.print("Enter Check-out Day: ");
                    int outDay = scanner.nextInt();
                    LocalDate checkOut = LocalDate.of(outYear, outMonth, outDay);
                    if (!checkOut.isAfter(checkIn)) {
                    System.out.println("Invalid dates! Check-out must be after check-in.");
                       break;
                    }
                    
                    Booking booking = new Booking(customerId, customer, selectedRoom, checkIn, checkOut);

                    hotel.addBooking(booking);
                    selectedRoom.setAvailable(false);

                    System.out.println("Total Price: €" + booking.getTotalPrice());
                    break;

                case 3:
                    hotel.displayBookings();
                    break;

                case 4:
                    hotel.displayTotalPayment();
                    break;

                case 5:
                    System.out.print("Enter Booking ID: ");
                    int bookingId = scanner.nextInt();
                    hotel.cancelBooking(bookingId);
                    break;

                case 6:
                    System.out.println("Thank you for using City Palace!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);

        scanner.close();
    }
}
