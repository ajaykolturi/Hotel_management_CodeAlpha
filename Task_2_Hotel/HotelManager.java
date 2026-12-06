import java.util.ArrayList;

public class HotelManager {

    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Reservation> reservations = new ArrayList<>();

    int bookingCounter = 101;

    HotelManager() {

        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));
        rooms.add(new Room(301, "Suite", 4000));
    }

    void displayRooms() {

        System.out.println("\nROOM NO | CATEGORY | PRICE | STATUS");

        for (Room r : rooms) {
            r.displayRoom();
        }
    }

    void searchCategory(String category) {

        boolean found = false;

        for (Room r : rooms) {

            if (r.getCategory().equalsIgnoreCase(category)
                    && r.isAvailable()) {

                r.displayRoom();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available rooms in this category.");
        }
    }

    void bookRoom(int roomNumber, String name) {

        for (Room r : rooms) {

            if (r.getRoomNumber() == roomNumber && r.isAvailable()) {

                Reservation booking =
                    new Reservation(bookingCounter++, name, r);

                reservations.add(booking);

                r.setAvailable(false);

                System.out.println("Room booked successfully!");
                System.out.println("Booking ID: " + booking.getBookingId());

                return;
            }
        }

        System.out.println("Room unavailable or invalid room number.");
    }

    void cancelBooking(int id) {

        for (Reservation res : reservations) {

            if (res.getBookingId() == id) {

                res.getRoom().setAvailable(true);

                reservations.remove(res);

                System.out.println("Booking cancelled successfully!");
                return;
            }
        }

        System.out.println("Booking ID not found.");
    }

    void viewBooking(int id) {

        for (Reservation res : reservations) {

            if (res.getBookingId() == id) {

                res.displayBooking();
                return;
            }
        }

        System.out.println("Booking not found.");
    }

    void makePayment(int id) {

        for (Reservation res : reservations) {

            if (res.getBookingId() == id) {

                if (!res.isPaid()) {
                    res.makePayment();
                } else {
                    System.out.println("Payment already completed.");
                }

                return;
            }
        }

        System.out.println("Booking ID not found.");
    }
}