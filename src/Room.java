public class Room {

    private int roomNumber;
    private String roomType;
    private double pricePerNight;
    private String status;

    public Room(int roomNumber, String roomType, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.status = "Available";
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public String getRoomStatus() {
        return status;
    }

    public void setRoomStatus(String status) {
        this.status = status;
    }

    public void releaseRoom() {
        status = "Available";
    }

    public void displayRoomDetails() {
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Room Type: " + roomType);
        System.out.println("Price per Night: €" + pricePerNight);
        System.out.println("Status: " + status);
    }
}
