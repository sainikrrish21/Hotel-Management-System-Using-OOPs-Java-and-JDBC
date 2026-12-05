package model;
import dao.BookingDAO;
import java.util.ArrayList;
import dao.PaymentDAO;
import dao.RoomDAO;
import dao.GuestDAO;


public class Hotel {
    private BookingDAO bookingDAO = new BookingDAO();
    private PaymentDAO paymentDAO = new PaymentDAO();
    private GuestDAO guestDAO = new GuestDAO();
    // Hotel attributes
    private String hotelName;

    // List to store rooms
    private ArrayList<Room> rooms;
    private ArrayList<Guest> guests;
    private ArrayList<Booking> bookings;
    private ArrayList<Payment> payments;

    // Constructor
    public Hotel(String hotelName) {
        this.hotelName = hotelName;
        this.rooms = new ArrayList<>();
        this.guests = new ArrayList<>();
        this.bookings = new ArrayList<>();
        this.payments = new ArrayList<>();
    }
    
    // Register a new guest
    public void registerGuest(Guest guest) {

        guests.add(guest);

        System.out.println("\nGuest registered successfully!");
        System.out.println("Guest ID: " + guest.getGuestId());
    }

    // Find guest using Guest ID
    public Guest findGuestById(int guestId) {

        for (Guest guest : guests) {

            if (guest.getGuestId() == guestId) {
                return guest;
            }
        }

        return null;
    }

    // Find room using Room Number
    public Room findRoomByNumber(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }

        return null;
    }

    // Book a room
    public boolean bookRoom(int bookingId, int guestId, int roomNumber,
                           java.time.LocalDate checkIn,
                           java.time.LocalDate checkOut) {

        Guest guest = findGuestById(guestId);
        Room room = findRoomByNumber(roomNumber);

        if (guest == null) {
            System.out.println("Guest not found!");
            return false;
        }

        if (room == null) {
            System.out.println("Room not found!");
            return false;
        }

        if (!isRoomAvailable(roomNumber, checkIn, checkOut)) {
            System.out.println("Sorry! This room is already booked for these dates.");
            return false;
        }

        try {

            Booking booking = new Booking(
                bookingId, guest, room, checkIn, checkOut
            );

            if (bookingDAO.addBooking(booking)) {
                bookings.add(booking);

                System.out.println("\nRoom booked successfully!");

                booking.displayBookingDetails();

                return true;

            } else {

                System.out.println("Could not save booking to database!");
                return false;
            }

        } catch (IllegalArgumentException e) {

            System.out.println("Booking failed: " + e.getMessage());
            return false;
        }
    }

    // Display all bookings
    public void displayAllBookings() {

        System.out.println("\n========== ALL BOOKINGS ==========");

        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking booking : bookings) {

            booking.displayBookingDetails();

            System.out.println("-----------------------------");
        }
    }

    // Display all registered guests
    public void displayAllGuests() {

        System.out.println("\n========== REGISTERED GUESTS ==========");

        if (guests.isEmpty()) {
            System.out.println("No guests registered yet.");
            return;
        }

        for (Guest guest : guests) {
            guest.displayGuestDetails();
            System.out.println("-------------------------");
        }
    }

    // Add a room to the hotel
    public void addRoom(Room room) {
        rooms.add(room);
        System.out.println("Room " + room.getRoomNumber() + " added successfully.");
    }

    // Display all rooms
    public void displayAllRooms() {

        System.out.println("\n========== ALL HOTEL ROOMS ==========");

        for (Room room : rooms) {
            room.displayRoomDetails();
            System.out.println("-------------------------");
        }
    }

    // Display available rooms for selected dates
    public void displayAvailableRooms(
            java.time.LocalDate checkIn,
            java.time.LocalDate checkOut) {

        System.out.println("\n========== AVAILABLE ROOMS ==========");

        boolean found = false;

        for (Room room : rooms) {

            if (isRoomAvailable(
                    room.getRoomNumber(), checkIn, checkOut)) {

                room.displayRoomDetails();
                System.out.println("-------------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms available for these dates.");
        }
    }

    // Process Payment
    public void processPayment(int paymentId, int bookingId, String paymentMethod) {

        for (Booking booking : bookings) {

            if (booking.getBookingId() == bookingId) {

                if (booking.isCancelled()) {
                    System.out.println("Cannot process payment for a cancelled booking!");
                    return;
                }

                // Check whether payment already exists
                for (Payment payment : payments) {

                    if (payment.getBookingId() == bookingId) {
                        System.out.println("Payment already processed for this booking!");
                        return;
                    }
                }

                Payment payment = new Payment(
                    paymentId,
                    bookingId,
                    booking.getTotalAmount(),
                    paymentMethod
                );

                if (paymentDAO.addPayment(payment)) {

                    payments.add(payment);

                    System.out.println("\nPayment processed successfully!");

                    payment.displayPaymentDetails();

                } else {

                    System.out.println("Payment could not be saved!");
                }

                return;
            }
        }

        System.out.println("Booking ID not found!");
    }

    // Display All Payments
    public void displayAllPayments() {

        System.out.println("\n========== PAYMENT RECORDS ==========");

        if (payments.isEmpty()) {
            System.out.println("No payment records found.");
            return;
        }

        for (Payment payment : payments) {
            payment.displayPaymentDetails();
            System.out.println("-----------------------------");
        }
    }

    // Check room availability for specific dates
    public boolean isRoomAvailable(int roomNumber, java.time.LocalDate checkIn, java.time.LocalDate checkOut) {

        Room room = findRoomByNumber(roomNumber);

        if (room == null) {
            return false;
        }

        for (Booking booking : bookings) {

            if (booking.getRoomNumber() == roomNumber
                    && !booking.isCancelled()) {

                boolean overlap =
                    checkIn.isBefore(booking.getCheckOutDate())
                    &&
                    checkOut.isAfter(booking.getCheckInDate());

                if (overlap) {
                    return false;
                }
            }
        }

        return true;
    }

    public void cancelBooking(int bookingId) {
    for (Booking booking : bookings) {
        if (booking.getBookingId() == bookingId) {

            if (booking.isCancelled()) {
                System.out.println("Booking is already cancelled.");
                return;
            }

            BookingDAO bookingDAO = new BookingDAO();

            if (bookingDAO.updateBookingStatus(bookingId, "Cancelled")) {
                booking.cancelBooking();
                System.out.println("Booking cancelled successfully.");
            } else {
                System.out.println("Failed to cancel booking in database.");
            }

            return;
        }
    }

    System.out.println("Booking not found.");
}
    // Load guests from MySQL
    public void loadGuestsFromDatabase() {

        guests.clear();

        guests.addAll(guestDAO.getAllGuests());

        System.out.println(
            guests.size() + " guests loaded from database."
        );
    }

    public void loadRoomsFromDatabase() {

        rooms.clear();

        RoomDAO roomDAO = new RoomDAO();

        rooms.addAll(roomDAO.getAllRooms());

        System.out.println(
            rooms.size() + " rooms loaded from database."
        );
    }

    public void loadBookingsFromDatabase() {

        bookings.clear();

        BookingDAO bookingDAO = new BookingDAO();

        bookings.addAll(bookingDAO.getAllBookings());

        System.out.println(
            bookings.size() + " bookings loaded from database."
        );
    }
    public void loadPaymentsFromDatabase() {
        payments.clear();
        PaymentDAO paymentDAO = new PaymentDAO();
        payments.addAll(paymentDAO.getAllPayments());

        System.out.println(payments.size() + " payments loaded from database.");
    }
}
