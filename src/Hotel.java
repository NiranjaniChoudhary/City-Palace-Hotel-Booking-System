import java.util.ArrayList;
import java.util.List;

public class Hotel {

    private String hotelName;
    private List<Room> rooms;
    private List<Booking> bookings;

    public Hotel(String hotelName) {
        this.hotelName = hotelName;
        this.rooms = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }

    public String getHotelName() {
        return hotelName;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public void displayRooms() {
        System.out.println("\n--- Hotel Rooms ---");

        if (rooms.isEmpty()) {
            System.out.println("No rooms available.");
            return;
        }

        for (Room room : rooms) {
            System.out.println("Room Number: " + room.getRoomNumber());
            System.out.println("Room Type: " + room.getRoomType());
            System.out.println("Price Per Night: €" + room.getPricePerNight());
            System.out.println("Available: " + (room.isAvailable() ? "Yes" : "No"));
            System.out.println("----------------------");
        }
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
        System.out.println("Booking added successfully!");
    }

    public void displayBookings() {
        System.out.println("\n--- Hotel Bookings ---");

        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking booking : bookings) {
            System.out.println("Booking ID: " + booking.getBookingId());
            System.out.println("Customer: " + booking.getCustomer().getName());
            System.out.println("Room Number: " + booking.getRoom().getRoomNumber());
            System.out.println("Total Price: €" + booking.getTotalPrice());
            System.out.println("----------------------");
        }
    }

    public void displayTotalPayment() {
        double totalPayment = 0;

        for (Booking booking : bookings) {
            totalPayment += booking.getTotalPrice();
        }

        System.out.println("--- City Palace Total Payment ---");
        System.out.println("Total Bookings: " + bookings.size());
        System.out.println("Total Payment: €" + totalPayment);
    }

    public void cancelBooking(int bookingId) {
        for (Booking booking : bookings) {
            if (booking.getBookingId() == bookingId) {
                booking.getRoom().setAvailable(true);
                bookings.remove(booking);
                System.out.println("Booking cancelled successfully!");
                return;
            }
        }

        System.out.println("Booking ID not found.");
    }
}