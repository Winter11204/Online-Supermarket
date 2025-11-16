package org.example.demo.dao;

import org.example.demo.model.CartItem;
import org.example.demo.utils.OracleConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CartDAO {

    public long createCart(long customerId) {
        String sql_seq = "SELECT seq_cart.NEXTVAL AS id FROM DUAL";
        // Sửa câu SQL, thêm cột STATUS và giá trị 'ACTIVE'
        String sql_insert = "INSERT INTO pttk_test1.TBLCART (id, customer_id, total, status) VALUES (?, ?, 0, 'ACTIVE')";
        long newCartId = -1;

        try (Connection conn = OracleConnection.getConnection()) {

            try (PreparedStatement pstmt_seq = conn.prepareStatement(sql_seq)) {
                ResultSet rs_seq = pstmt_seq.executeQuery();
                if (rs_seq.next()) {
                    newCartId = rs_seq.getLong("id");
                }
            }

            if (newCartId == -1) {
                System.err.println("Không thể lấy ID từ sequence seq_cart");
                return -1;
            }

            try (PreparedStatement pstmt_insert = conn.prepareStatement(sql_insert)) {
                pstmt_insert.setLong(1, newCartId);
                pstmt_insert.setLong(2, customerId);

                int affectedRows = pstmt_insert.executeUpdate();

                if (affectedRows > 0) {
                    return newCartId;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    public void addItemToCart(long cartId, long itemId, double retailPrice, long quantity) throws SQLException {
        String sql = "INSERT INTO pttk_test1.TBLSOLDITEM (id, quantity, retailprice, item_id, cart_id) VALUES (seq_solditem.NEXTVAL, ?, ?, ?, ?)";

        Connection conn = OracleConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql);

        pstmt.setLong(1, quantity);
        pstmt.setDouble(2, retailPrice);
        pstmt.setLong(3, itemId);
        pstmt.setLong(4, cartId);
        pstmt.executeUpdate();

        pstmt.close();
        conn.close();
    }

    public long getOrCreateCartIdByCustomerId(long customerId) {
        // Sửa câu SQL, chỉ tìm giỏ hàng có status = 'ACTIVE'
        String findSql = "SELECT id FROM pttk_test1.TBLCART WHERE customer_id = ? AND status = 'ACTIVE'";

        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(findSql)) {

            pstmt.setLong(1, customerId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getLong("id");
            } else {
                return createCart(customerId);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return createCart(customerId);
        }
    }

    public void updateCartStatus(long cartId, String status) {
        String sql = "UPDATE pttk_test1.TBLCART SET status = ? WHERE id = ?";
        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, status);
            pstmt.setLong(2, cartId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<CartItem> getCartItems(long cartId) {
        List<CartItem> items = new ArrayList<>();
        String sql = "SELECT s.id, s.item_id, i.name, s.retailprice, s.quantity FROM pttk_test1.TBLSOLDITEM s JOIN pttk_test1.TBLITEM i ON s.item_id = i.id WHERE s.cart_id = ?";
        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, cartId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                CartItem item = new CartItem();
                item.setId(rs.getLong("id"));
                item.setItemId(rs.getLong("item_id"));
                item.setItemName(rs.getString("name"));
                item.setRetailPrice(rs.getDouble("retailprice"));
                item.setQuantity(rs.getLong("quantity"));
                items.add(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }

    public void updateCartTotal(long cartId, double total) {
        String sql = "UPDATE pttk_test1.TBLCART SET total = ? WHERE id = ?";
        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, total);
            pstmt.setLong(2, cartId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
