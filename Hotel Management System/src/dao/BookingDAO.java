package dao;

import database.DBConnection;
import model.Booking;
import model.Guest;
import model.Room;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BookingDAO {

    public boolean addBooking(Booking booking) {

        String sql = "INSERT INTO bookings "
                   + "(booking_id, guest_id, room_number, check_in, "
                   + "check_out, total_amount, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, booking.getBookingId());
            pst.setInt(2, booking.getGuestId());
            pst.setInt(3, booking.getRoomNumber());
            pst.setDate(4, java.sql.Date.valueOf(booking.getCheckInDate()));
            pst.setDate(5, java.sql.Date.valueOf(booking.getCheckOutDate()));
            pst.setDouble(6, booking.getTotalAmount());
            pst.setString(7, booking.isCancelled() ? "Cancelled" : "Active");

            pst.executeUpdate();

            System.out.println("Booking saved to database!");
            return true;

        } catch (SQLException e) {

            System.out.println("Error saving booking: " + e.getMessage());
            return false;
        }
    }

    public List<Booking> getAllBookings() {

        List<Booking> bookingList = new ArrayList<>();

        String sql = "SELECT * FROM bookings";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery()) {

            GuestDAO guestDAO = new GuestDAO();
            RoomDAO roomDAO = new RoomDAO();

            while (rs.next()) {

                int guestId = rs.getInt("guest_id");
                int roomNumber = rs.getInt("room_number");

                Guest guest = guestDAO.findGuestById(guestId);
                Room room = roomDAO.findRoomByNumber(roomNumber);

                if (guest != null && room != null) {

                    Booking booking = new Booking(
                        rs.getInt("booking_id"),
                        guest,
                        room,
                        rs.getDate("check_in").toLocalDate(),
                        rs.getDate("check_out").toLocalDate()
                    );

                    if ("Cancelled".equals(rs.getString("status"))) {
                        booking.cancelBooking();
                    }

                    bookingList.add(booking);
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading bookings: " + e.getMessage());
        }

        return bookingList;
    }

    public boolean updateBookingStatus(int bookingId, String status) {
        String sql = "UPDATE bookings SET status = ? WHERE booking_id = ?";

        try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, bookingId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error updating booking status: " + e.getMessage());
            return false;
        }
    }
}