package dao;

import database.DBConnection;
import model.Room;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class RoomDAO {

    // Insert Room into MySQL
    public boolean addRoom(Room room) {

        String sql = "INSERT IGNORE INTO rooms "
                    + "(room_number, room_type, price_per_night) "
                    + "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, room.getRoomNumber());
            pst.setString(2, room.getRoomType());
            pst.setDouble(3, room.getPricePerNight());

            pst.executeUpdate();

            System.out.println("Room saved to database!");
            return true;

        } catch (SQLException e) {

            System.out.println("Error saving room: " + e.getMessage());
            return false;
        }
    }

    public List<Room> getAllRooms() {

        List<Room> roomList = new ArrayList<>();

        String sql = "SELECT * FROM rooms";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Room room = new Room(
                    rs.getInt("room_number"),
                    rs.getString("room_type"),
                    rs.getDouble("price_per_night")
                );

                roomList.add(room);
            }

        } catch (Exception e) {

            System.out.println("Error loading rooms: " + e.getMessage());
        }

        return roomList;
    }

    public Room findRoomByNumber(int number) {

        String sql = "SELECT * FROM rooms WHERE room_number = ?";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, number);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return new Room(
                    rs.getInt("room_number"),
                    rs.getString("room_type"),
                    rs.getDouble("price_per_night")
                );
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return null;
    }
}