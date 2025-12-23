package Model;

import java.sql.*;
import java.util.*;

import util.DBConnection;

public class OxygenStock {
    private int stockId;
    private int supplierId;
    private String oxygenType;
    private int quantity;
    private double price;
    private Timestamp lastUpdated;

    // Getters & Setters
    public int getStockId() { return stockId; }
    public void setStockId(int stockId) { this.stockId = stockId; }

    public int getSupplierId() { return supplierId; }
    public void setSupplierId(int supplierId) { this.supplierId = supplierId; }

    public String getOxygenType() { return oxygenType; }
    public void setOxygenType(String oxygenType) { this.oxygenType = oxygenType; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public Timestamp getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(Timestamp lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
    
    
}
