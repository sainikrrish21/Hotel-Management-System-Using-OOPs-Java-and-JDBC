package dao;

import database.DBConnection;
import model.Guest;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class GuestDAO {

    // Save Guest to MySQL
    public boolean addGuest(Guest guest) {

        String sql = "INSERT INTO guests "
                   + "(guest_id, name, phone_number, email) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, guest.getGuestId());
            pst.setString(2, guest.getName());
            pst.setString(3, guest.getPhoneNumber());
            pst.setString(4, guest.getEmail());

            pst.executeUpdate();

            System.out.println("Guest saved to database!");
            return true;

        } catch (SQLException e) {

            System.out.println("Error saving guest: " + e.getMessage());
            return false;
        }
    }

    public List<Guest> getAllGuests() {

        List<Guest> guestList = new ArrayList<>();

        String sql = "SELECT * FROM guests";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Guest guest = new Guest(
                    rs.getInt("guest_id"),
                    rs.getString("name"),
                    rs.getString("phone_number"),
                    rs.getString("email")
                );

                guestList.add(guest);
            }

        } catch (Exception e) {

            System.out.println("Error retrieving guests: " + e.getMessage());
        }

        return guestList;
    }

    public int getNextGuestId() {

        String sql = "SELECT COALESCE(MAX(guest_id), 0) + 1 AS next_id FROM guests";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("next_id");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return 1;
    }

    public Guest findGuestById(int id) {

        String sql = "SELECT * FROM guests WHERE guest_id = ?";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return new Guest(
                    rs.getInt("guest_id"),
                    rs.getString("name"),
                    rs.getString("phone_number"),
                    rs.getString("email")
                );
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return null;
}
}