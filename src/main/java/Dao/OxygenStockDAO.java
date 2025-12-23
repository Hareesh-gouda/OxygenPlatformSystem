package Dao;

import java.sql.*;
import java.util.*;
import Model.OxygenStock;
import util.DBConnection;

public class OxygenStockDAO {

    public void addStock(OxygenStock stock) {
        String sql = "INSERT INTO oxygen_stock (supplier_id, oxygen_type, quantity, price, last_updated) " +
                     "VALUES (?, ?, ?, ?, NOW())";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, stock.getSupplierId());
            ps.setString(2, stock.getOxygenType());
            ps.setInt(3, stock.getQuantity());
            ps.setDouble(4, stock.getPrice());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<OxygenStock> getStockBySupplier(int supplierId) {
        List<OxygenStock> list = new ArrayList<>();
        String sql = "SELECT * FROM oxygen_stock WHERE supplier_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, supplierId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                OxygenStock o = new OxygenStock();
                o.setStockId(rs.getInt("stock_id"));
                o.setSupplierId(rs.getInt("supplier_id"));
                o.setOxygenType(rs.getString("oxygen_type"));
                o.setQuantity(rs.getInt("quantity"));
                o.setPrice(rs.getDouble("price"));
                list.add(o);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public List<OxygenStock> getAllStock() {

        List<OxygenStock> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM oxygen_stock";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                OxygenStock o = new OxygenStock();
                o.setStockId(rs.getInt("stock_id"));
                o.setSupplierId(rs.getInt("supplier_id"));
                o.setOxygenType(rs.getString("oxygen_type"));
                o.setQuantity(rs.getInt("quantity"));
                o.setPrice(rs.getDouble("price"));
                o.setLastUpdated(rs.getTimestamp("last_updated"));

                list.add(o);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
