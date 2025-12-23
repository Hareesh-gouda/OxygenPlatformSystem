package Dao;

import java.sql.*;
import Model.Supplier;
import util.DBConnection;

public class SupplierDAO {

    // check supplier profile exists
    public Supplier getSupplierByUserId(int userId) {
        Supplier s = null;

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM suppliers WHERE user_id=?");
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                s = new Supplier();
                s.setSupplierId(rs.getInt("supplier_id"));
                s.setUserId(rs.getInt("user_id"));
                s.setCompanyName(rs.getString("company_name"));
                s.setAddress(rs.getString("address"));
                s.setContactNumber(rs.getString("contact_number"));
                s.setCity(rs.getString("city"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return s;
    }

    // insert supplier profile
    public boolean addSupplier(Supplier s) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO suppliers (user_id, company_name, address, contact_number, city) VALUES (?,?,?,?,?)");

            ps.setInt(1, s.getUserId());
            ps.setString(2, s.getCompanyName());
            ps.setString(3, s.getAddress());
            ps.setString(4, s.getContactNumber());
            ps.setString(5, s.getCity());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
