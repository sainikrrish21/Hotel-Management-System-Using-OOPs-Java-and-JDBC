import model.Room;
import model.Hotel;
import model.Guest;
import java.time.LocalDate;
import java.util.Scanner;
import database.DBConnection;
import java.sql.Connection;
import dao.RoomDAO;
import dao.GuestDAO;
import dao.BookingDAO;

public class Main {

    public static void main(String[] args) {
        Connection connection = DBConnection.getConnection();
        Scanner sc = new Scanner(System.in);
        RoomDAO roomDAO = new RoomDAO();
        GuestDAO guestDAO = new GuestDAO();

        // Create Hotel
        Hotel hotel = new Hotel("Grand Palace Hotel");
        hotel.loadGuestsFromDatabase();
        hotel.loadRoomsFromDatabase();
        hotel.loadBookingsFromDatabase();
        hotel.loadPaymentsFromDatabase();

        int choice;
        int guestId = guestDAO.getNextGuestId();
        int bookingId = 1001;
        int paymentId = 5001;

        do {

            System.out.println("\n================================");
            System.out.println("       GRAND PALACE HOTEL");
            System.out.println("================================");

            System.out.println("1. View All Rooms");
            System.out.println("2. View Available Rooms");
            System.out.println("3. Register New Guest");
            System.out.println("4. View Registered Guests");
            System.out.println("5. Book a Room");
            System.out.println("6. View All Bookings");
            System.out.println("7. Cancel Booking");
            System.out.println("8. Process Payment");
            System.out.println("9. View All Payments");
            System.out.println("10. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    hotel.displayAllRooms();
                    break;

                case 2: {

                    System.out.println("\n========== CHECK ROOM AVAILABILITY ==========");

                    System.out.print("Enter Check-in Date (YYYY-MM-DD): ");
                    String availabilityCheckIn = sc.next();

                    System.out.print("Enter Check-out Date (YYYY-MM-DD): ");
                    String availabilityCheckOut = sc.next();

                    try {

                        LocalDate checkIn = LocalDate.parse(availabilityCheckIn);
                        LocalDate checkOut = LocalDate.parse(availabilityCheckOut);

                        if (!checkOut.isAfter(checkIn) ||
                            checkIn.isBefore(LocalDate.now())) {

                            System.out.println("Invalid booking dates!");

                        } else {

                            hotel.displayAvailableRooms(checkIn, checkOut);
                        }

                    } catch (java.time.format.DateTimeParseException e) {

                        System.out.println("Invalid date format!");

                    }

                    break;
                }

                case 3:

                    System.out.println("\n========== GUEST REGISTRATION ==========");

                    System.out.print("Enter Guest Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    try {

                        Guest guest = new Guest(
                            guestId, name, phone, email
                        );

                        if (guestDAO.addGuest(guest)) {

                            hotel.registerGuest(guest);
                            guestId++;

                        } else {

                            System.out.println("Guest registration failed!");
                        }
                    } catch (IllegalArgumentException e) {

                        System.out.println("\nRegistration Failed: " + e.getMessage());

                    }

                    break;

                case 4:
                    hotel.displayAllGuests();
                    break;
                
                case 5: {

                    System.out.println("\n========== ROOM BOOKING ==========");

                    System.out.print("Enter Guest ID: ");
                    int gId = sc.nextInt();

                    System.out.print("Enter Check-in Date (YYYY-MM-DD): ");
                    String bookingCheckInInput = sc.next();

                    System.out.print("Enter Check-out Date (YYYY-MM-DD): ");
                    String bookingCheckOutInput = sc.next();

                    try {

                        LocalDate checkIn = LocalDate.parse(bookingCheckInInput);
                        LocalDate checkOut = LocalDate.parse(bookingCheckOutInput);

                        if (!checkOut.isAfter(checkIn) ||
                            checkIn.isBefore(LocalDate.now())) {

                            System.out.println("Invalid booking dates!");
                            break;
                        }

                        // Display rooms available for these dates
                        hotel.displayAvailableRooms(checkIn, checkOut);

                        System.out.print("\nEnter Room Number: ");
                        int rNumber = sc.nextInt();

                        boolean success = hotel.bookRoom(
                            bookingId,
                            gId,
                            rNumber,
                            checkIn,
                            checkOut
                        );

                        if (success) {
                            bookingId++;
                        }

                    } catch (java.time.format.DateTimeParseException e) {

                        System.out.println("Invalid date format!");

                    } catch (IllegalArgumentException e) {

                        System.out.println("Booking Failed: " + e.getMessage());
                    }

                    break;
                }

                case 6:
                    hotel.displayAllBookings();
                    break;

                case 7:
                    System.out.println("\n========== CANCEL BOOKING ==========");
                    System.out.print("Enter Booking ID: ");
                    int cancelId = sc.nextInt();
                    hotel.cancelBooking(cancelId);
                    break;

                case 8:

                    System.out.println("\n========== PROCESS PAYMENT ==========");

                    System.out.print("Enter Booking ID: ");
                    int bId = sc.nextInt();

                    System.out.println("\nSelect Payment Method:");
                    System.out.println("1. Cash");
                    System.out.println("2. UPI");
                    System.out.println("3. Card");

                    System.out.print("Enter your choice: ");
                    int methodChoice = sc.nextInt();

                    String method = "";

                    switch (methodChoice) {

                        case 1:
                            method = "Cash";
                            break;

                        case 2:
                            method = "UPI";
                            break;

                        case 3:
                            method = "Card";
                            break;

                        default:
                            System.out.println("Invalid payment method!");
                            break;
                    }

                    if (methodChoice >= 1 && methodChoice <= 3) {

                        hotel.processPayment(paymentId, bId, method);
                        paymentId++;
                    }

                    break;

                case 9:
                    hotel.displayAllPayments();
                    break;

                case 10:
                    System.out.println("\nThank you for visiting Grand Palace Hotel!");
                    break;

                default:
                    System.out.println("\nInvalid choice! Please try again.");
            }

        } while (choice != 10);

        sc.close();
    }
}
