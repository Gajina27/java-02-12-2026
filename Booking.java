
import java.util.Arrays;

public class Booking {

    private final String guestName;
    private final int roomNumber;
    private final String[] services;

    // Constructor
    Booking(String guestName, int roomNumber, String[] services) {

        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.services = services.clone();
    }

    // Getter returns a copy
    public String[] getServices() {
        return services.clone();
    }

    // Copy constructor
    Booking(Booking b) {
        this(b.guestName, b.roomNumber, b.services);
    }

    void display() {
        System.out.println("Guest Name: " + guestName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Services: " +
                Arrays.toString(services));
    }

    public static void main(String[] args) {

        String[] originalServices = {
            "Spa", "Breakfast", "Swimming"
        };

        Booking b1 = new Booking(
                "Arun", 101, originalServices);

        Booking b2 = new Booking(b1);

        // Change original array
        originalServices[0] = "Changed";

        // Change array returned by getter
        String[] received = b1.getServices();
        received[1] = "Changed";

        System.out.println("Original Booking:");
        b1.display();

        System.out.println("\nCopied Booking:");
        b2.display();
    }
}
