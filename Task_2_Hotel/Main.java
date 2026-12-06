import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HotelManager hotel = new HotelManager();

        int choice;

        do {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Display Available Rooms");
            System.out.println("2. Search Rooms by Category");
            System.out.println("3. Book a Room");
            System.out.println("4. Cancel Reservation");
            System.out.println("5. View Booking Details");
            System.out.println("6. Make Payment");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    hotel.displayRooms();
                    break;

                case 2:

                    sc.nextLine();

                    System.out.print("Enter category (Standard/Deluxe/Suite): ");
                    String category = sc.nextLine();

                    hotel.searchCategory(category);
                    break;

                case 3:

                    System.out.print("Enter Room Number: ");
                    int roomNo = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    hotel.bookRoom(roomNo, name);
                    break;

                case 4:

                    System.out.print("Enter Booking ID: ");
                    int cancelId = sc.nextInt();

                    hotel.cancelBooking(cancelId);
                    break;

                case 5:

                    System.out.print("Enter Booking ID: ");
                    int viewId = sc.nextInt();

                    hotel.viewBooking(viewId);
                    break;

                case 6:

                    System.out.print("Enter Booking ID: ");
                    int paymentId = sc.nextInt();

                    hotel.makePayment(paymentId);
                    break;

                case 7:

                    System.out.println("Thank you for visiting!");
                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}