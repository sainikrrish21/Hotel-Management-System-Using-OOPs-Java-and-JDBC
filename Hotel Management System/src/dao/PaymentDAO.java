package dao;

import database.DBConnection;
import model.Payment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

    // Save Payment to MySQL
    public boolean addPayment(Payment payment) {

        String sql = "INSERT INTO payments "
                   + "(payment_id, booking_id, amount, "
                   + "payment_method, payment_status, payment_date) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, payment.getPaymentId());
            pst.setInt(2, payment.getBookingId());
            pst.setDouble(3, payment.getAmount());
            pst.setString(4, payment.getPaymentMethod());
            pst.setString(5, payment.getPaymentStatus());
            pst.setDate(6, java.sql.Date.valueOf(payment.getPaymentDate()));

            pst.executeUpdate();

            System.out.println("Payment saved to database!");
            return true;

        } catch (SQLException e) {

            System.out.println("Error saving payment: " + e.getMessage());
            return false;
        }
    }
    public List<Payment> getAllPayments() {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT * FROM payments";

        try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Payment payment = new Payment(
                    rs.getInt("payment_id"),
                    rs.getInt("booking_id"),
                    rs.getDouble("amount"),
                    rs.getString("payment_method")
                );

                payments.add(payment);
            }

        } catch (Exception e) {
            System.out.println("Error loading payments: " + e.getMessage());
        }

        return payments;
    }
}
