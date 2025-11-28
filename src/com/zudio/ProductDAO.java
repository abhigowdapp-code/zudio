package com.zudio;

import java.sql.*;

public class ProductDAO {

    private Connection con = DBConnection.getConnection();

    public void addProduct(Product p) {
        String sql = "INSERT INTO product(name, category, price, quantity) VALUES (?,?,?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getQuantity());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void updateProduct(Product p) {
        String sql = "UPDATE product SET name=?, category=?, price=?, quantity=? WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getQuantity());
            ps.setInt(5, p.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deleteProduct(int id) {
        String sql = "DELETE FROM product WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public Product getProductById(int id) {
        String sql = "SELECT * FROM product WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                Product p = new Product();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setCategory(rs.getString("category"));
                p.setPrice(rs.getDouble("price"));
                p.setQuantity(rs.getInt("quantity"));
                return p;
            }
        } catch(SQLException e){ e.printStackTrace(); }
        return null;
    }

    public ResultSet getAllProducts() {
        try {
            Statement st = con.createStatement();
            return st.executeQuery("SELECT * FROM product");
        } catch(SQLException e){ e.printStackTrace(); }
        return null;
    }

    // CART OPERATIONS
    public void addToCart(int productId, int qty) {
        String check = "SELECT quantity FROM cart WHERE product_id=?";
        String insert = "INSERT INTO cart(product_id, quantity) VALUES (?, ?)";
        String update = "UPDATE cart SET quantity=? WHERE product_id=?";
        try (PreparedStatement psCheck = con.prepareStatement(check)) {
            psCheck.setInt(1, productId);
            ResultSet rs = psCheck.executeQuery();
            if(rs.next()){
                int oldQty = rs.getInt("quantity");
                try(PreparedStatement psUpdate = con.prepareStatement(update)){
                    psUpdate.setInt(1, oldQty+qty);
                    psUpdate.setInt(2, productId);
                    psUpdate.executeUpdate();
                }
            } else {
                try(PreparedStatement psInsert = con.prepareStatement(insert)){
                    psInsert.setInt(1, productId);
                    psInsert.setInt(2, qty);
                    psInsert.executeUpdate();
                }
            }
        } catch(SQLException e){ e.printStackTrace(); }
    }

    public ResultSet getCartProducts() {
        try {
            String sql = "SELECT c.product_id, p.name, p.price, c.quantity FROM cart c JOIN product p ON c.product_id=p.id";
            Statement st = con.createStatement();
            return st.executeQuery(sql);
        } catch(SQLException e){ e.printStackTrace(); }
        return null;
    }

    public void clearCart() {
        try (Statement st = con.createStatement()) {
            st.executeUpdate("DELETE FROM cart");
        } catch(SQLException e){ e.printStackTrace(); }
    }

    // 🔹 Add this method to fix the error
    public void updateProductStock(int productId, int soldQty){
        String sql = "UPDATE product SET quantity = quantity - ? WHERE id = ?";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, soldQty);
            ps.setInt(2, productId);
            ps.executeUpdate();
        } catch(SQLException e){ e.printStackTrace(); }
    }
}
