public class Reservation {
    private int bookingId;
    private String customerName;
    private Room room;
    private boolean paid;

    Reservation(int bookingId, String customerName, Room room) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.room = room;
        this.paid = false;
    }

    public int getBookingId() {
        return bookingId;
    }

    public Room getRoom() {
        return room;
    }

    public boolean isPaid() {
        return paid;
    }

    public void makePayment() {
        paid = true;
        System.out.println("Payment successful!");
    }

    void displayBooking() {
        System.out.println("\nBooking ID: " + bookingId);
        System.out.println("Customer: " + customerName);
        System.out.println("Room Number: " + room.getRoomNumber());
        System.out.println("Category: " + room.getCategory());
        System.out.println("Amount: Rs." + room.getPrice());
        System.out.println("Payment: " + (paid ? "Paid" : "Pending"));
    }
}