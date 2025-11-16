package org.example.demo.dao;

import org.example.demo.model.Order;
import org.example.demo.utils.OracleConnection;
import java.sql.*;

public class OrderDAO {

    public long createOrder(Order order) {
        String sql_seq = "SELECT seq_invoice.NEXTVAL AS id FROM DUAL";
        String sql_insert = "INSERT INTO pttk_test1.TBLINVOICE (id, purchasedate, taxvat, overall, cart_id, salesstaff_id) VALUES (?, CURRENT_TIMESTAMP, ?, ?, ?, ?)";
        long newOrderId = -1;

        try (Connection conn = OracleConnection.getConnection()) {

            try (PreparedStatement pstmt_seq = conn.prepareStatement(sql_seq)) {
                ResultSet rs_seq = pstmt_seq.executeQuery();
                if (rs_seq.next()) {
                    newOrderId = rs_seq.getLong("id");
                }
            }

            if (newOrderId == -1) {
                System.err.println("Không thể lấy ID từ sequence seq_invoice");
                return -1;
            }

            try (PreparedStatement pstmt_insert = conn.prepareStatement(sql_insert)) {
                pstmt_insert.setLong(1, newOrderId); // ID từ sequence
                pstmt_insert.setDouble(2, order.getTaxVat());
                pstmt_insert.setDouble(3, order.getOverall());
                pstmt_insert.setLong(4, order.getCartId());
                pstmt_insert.setLong(5, order.getSalesStaffId());

                int affectedRows = pstmt_insert.executeUpdate();

                if (affectedRows > 0) {
                    return newOrderId;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    /**
     * Hàm cập nhật số lượng tồn kho
     */
    public void updateItemQuantity(long itemId, long quantityToReduce) {
        String sql = "UPDATE pttk_test1.TBLITEM SET quantity = quantity - ? WHERE id = ?";
        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, quantityToReduce);
            pstmt.setLong(2, itemId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public long getRandomSalesStaffId() {
        String sql = "SELECT STAFF_ID FROM (SELECT STAFF_ID FROM pttk_test1.TBLSALESSTAFF ORDER BY DBMS_RANDOM.VALUE) WHERE ROWNUM = 1";

        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getLong("STAFF_ID");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }
}