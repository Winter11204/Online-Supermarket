package org.example.demo.dao;

import org.example.demo.model.Item;
import org.example.demo.utils.OracleConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemDAO {
    
    public Item findById(long id) {
        String sql = "SELECT id, name, purchaseprice, retailprice, descriptions, quantity, supplier_id FROM pttk_test1.TBLITEM WHERE id = ?";
        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapRowToItem(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Item> searchByName(String name) {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT id, name, purchaseprice, retailprice, descriptions, quantity, supplier_id FROM pttk_test1.TBLITEM WHERE UPPER(name) LIKE ? ORDER BY name";
        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + name.toUpperCase() + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                items.add(mapRowToItem(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }

    public List<Item> getAllItems() {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT id, name, purchaseprice, retailprice, descriptions, quantity, supplier_id FROM pttk_test1.TBLITEM";
        try (Connection conn = OracleConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                items.add(mapRowToItem(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }

    public void createItem(Item item) {
        String sql = "INSERT INTO pttk_test1.TBLITEM (id, name, purchaseprice, retailprice, descriptions, quantity, supplier_id) VALUES (seq_item.NEXTVAL, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, item.getName());
            pstmt.setDouble(2, item.getPurchasePrice());
            pstmt.setDouble(3, item.getRetailPrice());
            pstmt.setString(4, item.getDescriptions());
            pstmt.setLong(5, item.getQuantity());
            pstmt.setLong(6, item.getSupplierId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateItem(Item item) {
        String sql = "UPDATE pttk_test1.TBLITEM SET name = ?, purchaseprice = ?, retailprice = ?, descriptions = ?, quantity = ?, supplier_id = ? WHERE id = ?";
        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, item.getName());
            pstmt.setDouble(2, item.getPurchasePrice());
            pstmt.setDouble(3, item.getRetailPrice());
            pstmt.setString(4, item.getDescriptions());
            pstmt.setLong(5, item.getQuantity());
            pstmt.setLong(6, item.getSupplierId());
            pstmt.setLong(7, item.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteItem(long id) {
        String sql = "DELETE FROM pttk_test1.TBLITEM WHERE id = ?";
        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Item mapRowToItem(ResultSet rs) throws SQLException {
        Item item = new Item();
        item.setId(rs.getLong("id"));
        item.setName(rs.getString("name"));
        item.setPurchasePrice(rs.getDouble("purchaseprice"));
        item.setRetailPrice(rs.getDouble("retailprice"));
        item.setDescriptions(rs.getString("descriptions"));
        item.setQuantity(rs.getLong("quantity"));
        item.setSupplierId(rs.getLong("supplier_id"));
        return item;
    }
}
