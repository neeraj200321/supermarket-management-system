package dao;

import model.Product;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    // ✅ ADD PRODUCT
    public void addProduct(Product p) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO product(name, price, quantity) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, p.getName());
        ps.setDouble(2, p.getPrice());
        ps.setInt(3, p.getQuantity());
        ps.executeUpdate();
        con.close();
    }

    // ✅ VIEW ALL PRODUCTS
    public List<Product> getAllProducts() throws Exception {
        List<Product> list = new ArrayList<>();
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM product");

        while (rs.next()) {
            Product p = new Product();
            p.setId(rs.getInt("id"));
            p.setName(rs.getString("name"));
            p.setPrice(rs.getDouble("price"));
            p.setQuantity(rs.getInt("quantity"));
            list.add(p);
        }

        con.close();
        return list;
    }

    // ✅ UPDATE QUANTITY
    public void updateQuantity(int id, int qty) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "UPDATE product SET quantity=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, qty);
        ps.setInt(2, id);
        ps.executeUpdate();
        con.close();
    }

    // ✅ DELETE PRODUCT
    public void deleteProduct(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "DELETE FROM product WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}
