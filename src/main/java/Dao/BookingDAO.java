package Dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import Model.Booking;
import util.DBConnection;

public class BookingDAO {

    // 🔹 CREATE BOOKING (CUSTOMER)
    public void createBooking(Booking b) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO bookings (user_id, stock_id, quantity, booking_date, status) "
                       + "VALUES (?, ?, ?, CURRENT_TIMESTAMP, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, b.getUserId());
            ps.setInt(2, b.getStockId());
            ps.setInt(3, b.getQuantity());
            ps.setString(4, b.getStatus());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 VIEW BOOKINGS BY CUSTOMER
    public List<Booking> getBookingsByUser(int userId) {
        List<Booking> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM bookings WHERE user_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Booking b = new Booking();
                b.setBookingId(rs.getInt("booking_id"));
                b.setUserId(rs.getInt("user_id"));
                b.setStockId(rs.getInt("stock_id"));
                b.setQuantity(rs.getInt("quantity"));
                b.setBookingDate(rs.getTimestamp("booking_date"));
                b.setStatus(rs.getString("status"));

                list.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 🔹 VIEW BOOKINGS FOR SUPPLIER (JOIN)
    public List<Booking> getBookingsBySupplier(int supplierId) {
        List<Booking> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT b.* FROM bookings b "
                       + "JOIN oxygen_stock os ON b.stock_id = os.stock_id "
                       + "WHERE os.supplier_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, supplierId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Booking b = new Booking();
                b.setBookingId(rs.getInt("booking_id"));
                b.setUserId(rs.getInt("user_id"));
                b.setStockId(rs.getInt("stock_id"));
                b.setQuantity(rs.getInt("quantity"));
                b.setBookingDate(rs.getTimestamp("booking_date"));
                b.setStatus(rs.getString("status"));

                list.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 🔹 UPDATE BOOKING STATUS (SUPPLIER)
    public void updateBookingStatus(int bookingId, String status) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE bookings SET status = ? WHERE booking_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, bookingId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
