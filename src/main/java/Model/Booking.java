package Model;

import java.sql.Timestamp;

public class Booking {

    private int bookingId;
    private int userId;
    private int stockId;
    private int quantity;
    private Timestamp bookingDate;
    private String status;

    // 🔹 Default Constructor
    public Booking() {}

    // 🔹 Parameterized Constructor
    public Booking(int userId, int stockId, int quantity, String status) {
        this.userId = userId;
        this.stockId = stockId;
        this.quantity = quantity;
        this.status = status;
    }

    // 🔹 Getters and Setters

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getStockId() {
        return stockId;
    }

    public void setStockId(int stockId) {
        this.stockId = stockId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Timestamp getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(Timestamp bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
